package ro.uvt.info.dw.mongo.models;

import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Map;

@Document("data")
@CompoundIndex(name = "key", def = "{'assetId' : 1, 'dataSourceId': 1, 'businessDateYear': 1, 'businessDate': -1, 'systemTime': -1}")
public record Data(
    @Field("asset_id")
    String assetId,

    @Field("data_source_id")
    String dataSourceId,

    @Field("business_date_year")
    int businessDateYear,

    @Field("business_date")
    LocalDate businessDate,

    @Field("system_time")
    LocalDate systemTime,

    @Field("values_blob")
    Map<String, byte[]> valuesBlob,

    @Field("values_boolean")
    Map<String, Boolean> valuesBoolean,

    @Field("values_double")
    Map<String, Double> valuesDouble,

    @Field("values_int")
    Map<String, Integer> valuesInt,

    @Field("values_text")
    Map<String, String> valuesString,

    @Field("values_timestamp")
    Map<String, LocalDate> valuesTimestamp) {

    public record PartitionKey(String assetId, String dataSourceId, int businessDateYear) implements Serializable {
    }
}
