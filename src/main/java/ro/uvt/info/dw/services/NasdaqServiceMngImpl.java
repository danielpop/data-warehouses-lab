package ro.uvt.info.dw.services;

import com.jimmoores.quandl.DataSetRequest;
import com.jimmoores.quandl.SessionOptions;
import com.jimmoores.quandl.classic.ClassicQuandlSession;
import org.springframework.stereotype.Component;
import org.threeten.bp.ZoneId;
import ro.uvt.info.dw.mongo.*;
import ro.uvt.info.dw.mongo.models.Asset;
import ro.uvt.info.dw.mongo.models.Data;
import ro.uvt.info.dw.mongo.models.DataSource;

import java.time.Instant;
import java.time.LocalDate;
import java.util.HashMap;
import java.util.HashSet;

//@Component
public record NasdaqServiceMngImpl(
        MngAssetsRepository assetsRepository,
        MngDataSourcesRepository dataSourcesRepository,
        MngDataRepository dataRepository
    ) implements IngestService {

    private static final String AUTH_TOKEN = "YV-ue3tMP_o5XffuftfA";

    @Override
    public void loadDataForSymbol(String symbol) {
        var session = ClassicQuandlSession.create(SessionOptions.Builder.withAuthToken(AUTH_TOKEN).build());
        var tabularResult = session.getDataSet(DataSetRequest.Builder.of(symbol).build());

        // Create asset
        var asset = new Asset(
            symbol,
            LocalDate.now(),
            String.format("NASDAQ.%s", symbol),
            String.format("NASDAQ data for %s", symbol),
            new HashMap<>());

        assetsRepository.save(asset);

        // Create attributes
        var attributes = new HashSet<String>();

        for(String columnName : tabularResult.getHeaderDefinition().getColumnNames()) {
            //String id = "NASDAQ." + columnName.replaceAll("\\s", "_").replace(".", "");
            attributes.add(columnName/*id*/);
        }

        // Create time-series definition
        var dataSource = new DataSource(
                "NASDAQ.WIKI",
                LocalDate.now(),
                "NASDAQ Data Link / WIKI",
                "NASDAQ historical time-series from WIKI database",
                attributes);

        dataSourcesRepository.save(dataSource);

        // Populate timeseries data
        for(final var row : tabularResult) {

            var values = new HashMap<String, Double>();

            var businessDate = LocalDate.MIN;

            for(final var attribute : attributes) {
                if (attribute.contains("Date")) {
                    // use this as business date of TS record
                    var date = row.getLocalDate(attribute);
                    businessDate = LocalDate.ofInstant(
                        Instant.ofEpochSecond(date.atStartOfDay(ZoneId.systemDefault()).toInstant().getEpochSecond()),
                        java.time.ZoneId.systemDefault());
                } else {
                    Double value = row.getDouble(attribute);
                    values.put(attribute.replace(".", "_"), value);
                }
            }

            var record = new Data(
                    asset.id(),
                    dataSource.id(),
                    businessDate.getYear(),
                    businessDate,
                    LocalDate.now(),
                    null,
                    null,
                    values,
                    null,
                    null,
                    null);

            dataRepository.save(record);
        }
    }
}
