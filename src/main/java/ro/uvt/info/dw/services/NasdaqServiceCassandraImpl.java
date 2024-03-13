package ro.uvt.info.dw.services;

import com.jimmoores.quandl.DataSetRequest;
import com.jimmoores.quandl.SessionOptions;
import com.jimmoores.quandl.classic.ClassicQuandlSession;
import org.springframework.stereotype.Component;
import ro.uvt.info.dw.cassandra.AssetsRepository;
import ro.uvt.info.dw.cassandra.DataRepository;
import ro.uvt.info.dw.cassandra.DataSourcesRepository;
import ro.uvt.info.dw.cassandra.models.Asset;
import ro.uvt.info.dw.cassandra.models.Data;
import ro.uvt.info.dw.cassandra.models.DataSource;

import java.time.Instant;
import java.time.LocalDate;
import java.util.*;

@Component
public record NasdaqServiceCassandraImpl(
        AssetsRepository assetsRepository,
        DataSourcesRepository dataSourcesRepository,
        DataRepository dataRepository
    ) implements IngestService {

    private static final String AUTH_TOKEN = "YV-ue3tMP_o5XffuftfA";

    @Override
    public void loadDataForSymbol(String symbol) {
        var session = ClassicQuandlSession.create(SessionOptions.Builder.withAuthToken(AUTH_TOKEN).build());
        var tabularResult = session.getDataSet(DataSetRequest.Builder.of(symbol).build());

        // Create asset
        var asset = new Asset(
            symbol,
            new Date(),
            String.format("NASDAQ.%s", symbol),
            String.format("NASDAQ data for %s", symbol),
            new HashMap<>());

        assetsRepository.save(asset);

        // Create attributes
        //String id = "NASDAQ." + columnName.replaceAll("\\s", "_").replace(".", "");
        var attributes = new HashSet<>(tabularResult.getHeaderDefinition().getColumnNames());

        // Create time-series definition
        var dataSource = new DataSource(
                "NASDAQ.WIKI",
                new Date(),
                "NASDAQ Data Link / WIKI",
                "NASDAQ historical time-series from WIKI database",
                attributes);

        dataSourcesRepository.save(dataSource);

        // Populate timeseries data
        for(final var row : tabularResult) {

            final var values = new HashMap<String, Double>();

            var businessDate = LocalDate.MIN;

            for(final var attribute : attributes) {
                if (attribute.contains("Date")) {
                    // use this as business date of TS record
                    final var date = row.getLocalDate(attribute);
                    businessDate = LocalDate.of(date.getYear(), date.getMonthValue(), date.getDayOfMonth());
                } else {
                    final var value = row.getDouble(attribute);
                    values.put(attribute.replace(".", "_"), value);
                }
            }

            var record = new Data(
                    asset.getId(),
                    dataSource.getId(),
                    businessDate.getYear(),
                    businessDate,
                    new Date(),
                    null,
                    null,
                    values,
                    null,
                    null,
                    null);

            dataRepository.save(record);
        }
    }

    private static int getYear(Instant date) {
        final var cal = new GregorianCalendar();
        cal.setTimeInMillis(date.toEpochMilli());
        return cal.get(Calendar.YEAR);
    }

    private static int getYear(Date date) {
        final var cal = new GregorianCalendar();
        cal.setTime(date);
        return cal.get(Calendar.YEAR);
    }
}
