package ro.uvt.info.dw;

import com.jimmoores.quandl.DataSetRequest;
import com.jimmoores.quandl.Row;
import com.jimmoores.quandl.SessionOptions;
import com.jimmoores.quandl.TabularResult;
import com.jimmoores.quandl.classic.ClassicQuandlSession;
import org.springframework.boot.SpringApplication;
import org.springframework.boot.autoconfigure.SpringBootApplication;
import org.springframework.context.ApplicationContext;
import org.threeten.bp.LocalDate;
import org.threeten.bp.ZoneId;
import ro.uvt.info.dw.model.DataType;
import ro.uvt.info.dw.model.jpa.Asset;
import ro.uvt.info.dw.model.jpa.Attribute;
import ro.uvt.info.dw.model.jpa.TimeSeriesData;
import ro.uvt.info.dw.model.jpa.TimeSeriesDefinition;
import ro.uvt.info.dw.model.springdata.SDAttribute;
import ro.uvt.info.dw.repository.WarehouseRepositoryFactory;
import ro.uvt.info.dw.repository.cassandra_springdata.CassandraSDWarehouseRepositoryFactory;

import java.time.Instant;
import java.util.Date;
import java.util.HashSet;
import java.util.Set;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

@SpringBootApplication
public class IngestFromQuandl_Cassandra_SD {

    private static final String AUTH_TOKEN = "YV-ue3tMP_o5XffuftfA";

    public static void main(String[] args) {
        // Gets a handle of dependency injection context
        ApplicationContext context = SpringApplication.run(IngestFromQuandl_Cassandra_SD.class, args);

        // final WarehouseRepositoryFactory target = MongoWarehouseRepositoryFactory.instance();
        // final WarehouseRepositoryFactory target = CassandraWarehouseRepositoryFactory.instance();
        final WarehouseRepositoryFactory target = CassandraSDWarehouseRepositoryFactory.instance(context);

        Iterable<SDAttribute> attributeList = target.getRepository(SDAttribute.class)
            .findAll("QUANDL.Split_Ratio");

        StreamSupport.stream(attributeList.spliterator(), false)
            .forEach(System.out::println);

//        SparkConf conf = new SparkConf()
//                .setAppName("Data Warehouses 1");
//        conf.set("spark.cassandra.connection.host", "10.128.0.5");
//        //conf.set("spark.kryoserializer.buffer.max","512");
//        //conf.set("spark.kryoserializer.buffer","256");
//
//        SparkContext sc = new  /*Java*/SparkContext(conf);
//
////        val sc = new SparkContext(conf)
////        SparkSQL Sessions perform a similar role for the Dataframe API. They are initialised as follows:
//        Object session = SparkSession
//            .builder()
//            .appName("Calculate Average Spending Per County")
//            .getOrCreate();

//
//        target.getRepository(SDAttribute.class)
//            .save(new SDAttribute().id("appl").systemTime(new Date()).name("Apple Co.").description("Best company ever"));
//
//        attributeList = target.getRepository(SDAttribute.class)
//            .findAll("appl");

//        final String symbol = "WIKI/FB";
//
//        loadFinancialData(target, symbol);
//
//        testFinancialData(target, symbol);

        target.shutdown();
    }

    private static void loadFinancialData(
            final WarehouseRepositoryFactory target,
            final String symbol) {

        ClassicQuandlSession session = ClassicQuandlSession.create(SessionOptions.Builder.withAuthToken(AUTH_TOKEN).build());
        TabularResult tabularResult = session.getDataSet(DataSetRequest.Builder.of(symbol).build());

        // Create asset
        Asset asset = new Asset()
           .key(new Asset.PK().id(symbol).systemTime(new Date()));
        target.getRepository(Asset.class).save(asset);

        // Create attributes
        Set<Attribute> tsdAttributes = new HashSet<>();
        for(String columnName : tabularResult.getHeaderDefinition().getColumnNames()) {
            String id = "QUANDL." + columnName.replaceAll("\\s", "_").replace(".", "");
            Attribute attribute = target.getRepository(Attribute.class).findLatest(id).orElse(null);

            if (attribute == null) {
                DataType dataType = DataType.DECIMAL;
                if (columnName.contains("Date")) {
                    dataType = DataType.TIMESTAMP;
                }

                attribute = new Attribute()
                        .name(columnName)
                        .setDataType(dataType)
                        .description(columnName + "from Quandl")
                        .key(new Attribute.PK().id(id).systemTime(new Date()));

                attribute = target.getRepository(Attribute.class).save(attribute);
            }
            tsdAttributes.add(attribute);
        }

        // Create timeseries definition
        TimeSeriesDefinition tsDefinition = new TimeSeriesDefinition()
            .key(new TimeSeriesDefinition.PK().id("QUANDL.WIKI").systemTime(new Date()))
            .name("QUANDL WIKI")
            .description("Stock data from Quandl Wiki source")
            .publisher("Quandl Inc.")
            .type(0) // Stock data
            .attributes(tsdAttributes.stream().map(x -> x.key().id()).collect(Collectors.toSet()));
        target.getRepository(TimeSeriesDefinition.class).save(tsDefinition);

        // Populate timeseries data
        for(final Row row : tabularResult) {
            TimeSeriesData.PartitionKey key = new TimeSeriesData.PartitionKey()
                .assetId(asset.key().id())
                .tsDefinitionId(tsDefinition.key().id());

            TimeSeriesData tsData = new TimeSeriesData()
                .key(new TimeSeriesData.PK()
                    .id(key)
                    .systemTime(new Date()));

            for(final Attribute attribute : tsdAttributes) {
                //String value = row.getString(attribute.name());
                if (attribute.name().contains("Date")) {
                    // use this as business date of TS record
                    LocalDate value = row.getLocalDate(attribute.name());
                    Date date = Date.from(Instant.ofEpochSecond(value.atStartOfDay(ZoneId.systemDefault()).toInstant().getEpochSecond()));
                    tsData.key().id().businessDateYear(value.getYear());
                    tsData.key().businessDate(date);
                }
                else if(attribute.getDataType() == DataType.DECIMAL) {
                    Double value = row.getDouble(attribute.name());
                    tsData.valuesDouble().put(attribute.name(), value);
                }
                else if(attribute.getDataType() == DataType.STRING) {
                    String value = row.getString(attribute.name());
                    tsData.valuesText().put(attribute.name(), value);
                }
                else if(attribute.getDataType() == DataType.TIMESTAMP) {
                    LocalDate value = row.getLocalDate(attribute.name());
                    Date date = Date.from(Instant.ofEpochSecond(value.atStartOfDay(ZoneId.systemDefault()).toInstant().getEpochSecond()));
                    tsData.valuesDate().put(attribute.name(), date);
                }
                else {
                    throw new UnsupportedOperationException("Attribute type not supported (yet).");
                }

            }

            target.getRepository(TimeSeriesData.class).save(tsData);
        }
    }

    private static void loadFinancialDataCassandra(
        final WarehouseRepositoryFactory target,
        final String symbol) {

        ClassicQuandlSession session = ClassicQuandlSession.create(SessionOptions.Builder.withAuthToken(AUTH_TOKEN).build());
        TabularResult tabularResult = session.getDataSet(DataSetRequest.Builder.of(symbol).build());

        // Create asset
//        Asset asset = new Asset()
//           .key(new Asset.PK().id(symbol).systemTime(new Date()));
//        target.getRepository(Asset.class).save(asset);

        // Create attributes
        Set<SDAttribute> tsdAttributes = new HashSet<>();
        for(String columnName : tabularResult.getHeaderDefinition().getColumnNames()) {
            String id = "QUANDL." + columnName.replaceAll("\\s", "_").replace(".", "");
            SDAttribute attribute = target.getRepository(SDAttribute.class).findLatest(id).orElse(null);

            if (attribute == null) {
                DataType dataType = DataType.DECIMAL;
                if (columnName.contains("Date")) {
                    dataType = DataType.TIMESTAMP;
                }

                attribute = new SDAttribute()
                        .name(columnName)
                        .setDataType(dataType)
                        .description(columnName + "from Quandl")
                        .id(id)
                        .systemTime(new Date());
                        //.key(new Attribute.PK().id(id).systemTime(new Date()));

                attribute = target.getRepository(SDAttribute.class).save(attribute);
            }
            tsdAttributes.add(attribute);
        }

//        // Create timeseries definition
//        TimeSeriesDefinition tsDefinition = new TimeSeriesDefinition()
//            .key(new TimeSeriesDefinition.PK().id("QUANDL.WIKI").systemTime(new Date()))
//            .name("QUANDL WIKI")
//            .description("Stock data from Quandl Wiki source")
//            .publisher("Quandl Inc.")
//            .type(0) // Stock data
//            .attributes(tsdAttributes.stream().map(x -> x.key().id()).collect(Collectors.toSet()));
//        target.getRepository(TimeSeriesDefinition.class).save(tsDefinition);
//
//        // Populate timeseries data
//        for(final Row row : tabularResult) {
//            TimeSeriesData.PartitionKey key = new TimeSeriesData.PartitionKey()
//                .assetId(asset.key().id())
//                .tsDefinitionId(tsDefinition.key().id());
//
//            TimeSeriesData tsData = new TimeSeriesData()
//                .key(new TimeSeriesData.PK()
//                    .id(key)
//                    .systemTime(new Date()));
//
////            TimeSeriesDataOld tsData = new TimeSeriesDataOld()
////                .id(new TimeSeriesDataOld.PK()
////                    .assetId(asset.key().id())
////                    .tsDefinitionId(tsDefinition.key().id())
////                    .systemTime(new Date()));
//
//            for(final Attribute attribute : tsdAttributes) {
//                //String value = row.getString(attribute.name());
//                if (attribute.name().contains("Date")) {
//                    // use this as business date of TS record
//                    LocalDate value = row.getLocalDate(attribute.name());
//                    Date date = Date.from(Instant.ofEpochSecond(value.atStartOfDay(ZoneId.systemDefault()).toInstant().getEpochSecond()));
////                    com.datastax.driver.core.LocalDate cassandraDate = com.datastax.driver.core.LocalDate.fromYearMonthDay(
////                        value.getYear(), value.getMonthValue(), value.getDayOfMonth());
////                    com.datastax.driver.core.LocalDate ld = com.datastax.driver.core.LocalDate.fromDaysSinceEpoch((int)value.toEpochDay());
////                    tsData.id().businessDate(com.datastax.driver.core.LocalDate.fromDaysSinceEpoch((int)value.toEpochDay()));
////                    tsData.id().businessDate(date);
////                    tsData.id().businessDateYear(value.getYear());
//                    tsData.key().id().businessDateYear(value.getYear());
//                    tsData.key().businessDate(date);
//                }
//                else if(attribute.getDataType() == DataType.DECIMAL) {
//                    Double value = row.getDouble(attribute.name());
//                    tsData.valuesDouble().put(attribute.name(), value);
//                }
//                else if(attribute.getDataType() == DataType.STRING) {
//                    String value = row.getString(attribute.name());
//                    tsData.valuesText().put(attribute.name(), value);
//                }
//                else if(attribute.getDataType() == DataType.TIMESTAMP) {
//                    LocalDate value = row.getLocalDate(attribute.name());
//                    Date date = Date.from(Instant.ofEpochSecond(value.atStartOfDay(ZoneId.systemDefault()).toInstant().getEpochSecond()));
//                    tsData.valuesDate().put(attribute.name(), date);
//                }
//                else {
//                    throw new UnsupportedOperationException("Attribute type not supported (yet).");
//                }
//
//            }
//
//            target.getRepository(TimeSeriesData.class).save(tsData);
//        }
    }

    private static void testFinancialData(
        final WarehouseRepositoryFactory target,
        final String symbol) {

        final TimeSeriesData.PartitionKey key = new TimeSeriesData.PartitionKey()
                .assetId(symbol)
                .tsDefinitionId("QUANDL.WIKI")
                .businessDateYear(2018);

        long counter = 0;
        for (TimeSeriesData x: target.getRepository(TimeSeriesData.class).findAll(key)) {
            System.out.println(x);
            counter++;
        }

        assert (counter > 0);
    }
}
