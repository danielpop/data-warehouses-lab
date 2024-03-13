package ro.uvt.info.dw.cassandra.models;

import lombok.AllArgsConstructor;
import org.springframework.data.cassandra.core.cql.Ordering;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;

import java.io.Serializable;
import java.time.LocalDate;
import java.util.Date;
import java.util.Map;
import java.util.Objects;

@Table("data")
@lombok.Data
public final class Data {
    @PrimaryKeyColumn(name = "asset_id", ordinal = 0, type = PrimaryKeyType.PARTITIONED)
    private final String assetId;
    @PrimaryKeyColumn(name = "data_source_id", ordinal = 1, type = PrimaryKeyType.PARTITIONED)
    private final String dataSourceId;
    @PrimaryKeyColumn(name = "business_date_year", ordinal = 2, type = PrimaryKeyType.PARTITIONED)
    private final int businessDateYear;
    @PrimaryKeyColumn(name = "business_date", ordinal = 3, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
    private final LocalDate businessDate;
    @PrimaryKeyColumn(name = "system_time", ordinal = 4, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
    private final Date systemTime;
    @Column("values_blob")
    private final Map<String, byte[]> valuesBlob;
    @Column("values_boolean")
    private final Map<String, Boolean> valuesBoolean;
    @Column("values_double")
    private final Map<String, Double> valuesDouble;
    @Column("values_int")
    private final Map<String, Integer> valuesInt;
    @Column("values_text")
    private final Map<String, String> valuesString;
    @Column("values_timestamp")
    private final Map<String, LocalDate> valuesTimestamp;

    public Data(
            String assetId,

            String dataSourceId,

            int businessDateYear,

            LocalDate businessDate,

            Date systemTime,

            @Column("values_blob")
            Map<String, byte[]> valuesBlob,

            @Column("values_boolean")
            Map<String, Boolean> valuesBoolean,

            @Column("values_double")
            Map<String, Double> valuesDouble,

            @Column("values_int")
            Map<String, Integer> valuesInt,

            @Column("values_text")
            Map<String, String> valuesString,

            @Column("values_timestamp")
            Map<String, LocalDate> valuesTimestamp) {
        this.assetId = assetId;
        this.dataSourceId = dataSourceId;
        this.businessDateYear = businessDateYear;
        this.businessDate = businessDate;
        this.systemTime = systemTime;
        this.valuesBlob = valuesBlob;
        this.valuesBoolean = valuesBoolean;
        this.valuesDouble = valuesDouble;
        this.valuesInt = valuesInt;
        this.valuesString = valuesString;
        this.valuesTimestamp = valuesTimestamp;
    }

    @PrimaryKeyColumn(name = "asset_id", ordinal = 0, type = PrimaryKeyType.PARTITIONED)
    public String assetId() {
        return assetId;
    }

    @PrimaryKeyColumn(name = "data_source_id", ordinal = 1, type = PrimaryKeyType.PARTITIONED)
    public String dataSourceId() {
        return dataSourceId;
    }

    @PrimaryKeyColumn(name = "business_date_year", ordinal = 2, type = PrimaryKeyType.PARTITIONED)
    public int businessDateYear() {
        return businessDateYear;
    }

    @PrimaryKeyColumn(name = "business_date", ordinal = 3, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
    public LocalDate businessDate() {
        return businessDate;
    }

    @PrimaryKeyColumn(name = "system_time", ordinal = 4, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
    public Date systemTime() {
        return systemTime;
    }

    @Column("values_blob")
    public Map<String, byte[]> valuesBlob() {
        return valuesBlob;
    }

    @Column("values_boolean")
    public Map<String, Boolean> valuesBoolean() {
        return valuesBoolean;
    }

    @Column("values_double")
    public Map<String, Double> valuesDouble() {
        return valuesDouble;
    }

    @Column("values_int")
    public Map<String, Integer> valuesInt() {
        return valuesInt;
    }

    @Column("values_text")
    public Map<String, String> valuesString() {
        return valuesString;
    }

    @Column("values_timestamp")
    public Map<String, LocalDate> valuesTimestamp() {
        return valuesTimestamp;
    }

    @Override
    public boolean equals(Object obj) {
        if (obj == this) return true;
        if (obj == null || obj.getClass() != this.getClass()) return false;
        var that = (Data) obj;
        return Objects.equals(this.assetId, that.assetId) &&
                Objects.equals(this.dataSourceId, that.dataSourceId) &&
                this.businessDateYear == that.businessDateYear &&
                Objects.equals(this.businessDate, that.businessDate) &&
                Objects.equals(this.systemTime, that.systemTime) &&
                Objects.equals(this.valuesBlob, that.valuesBlob) &&
                Objects.equals(this.valuesBoolean, that.valuesBoolean) &&
                Objects.equals(this.valuesDouble, that.valuesDouble) &&
                Objects.equals(this.valuesInt, that.valuesInt) &&
                Objects.equals(this.valuesString, that.valuesString) &&
                Objects.equals(this.valuesTimestamp, that.valuesTimestamp);
    }

    @Override
    public int hashCode() {
        return Objects.hash(assetId, dataSourceId, businessDateYear, businessDate, systemTime, valuesBlob, valuesBoolean, valuesDouble, valuesInt, valuesString, valuesTimestamp);
    }

    @Override
    public String toString() {
        return "Data[" +
                "assetId=" + assetId + ", " +
                "dataSourceId=" + dataSourceId + ", " +
                "businessDateYear=" + businessDateYear + ", " +
                "businessDate=" + businessDate + ", " +
                "systemTime=" + systemTime + ", " +
                "valuesBlob=" + valuesBlob + ", " +
                "valuesBoolean=" + valuesBoolean + ", " +
                "valuesDouble=" + valuesDouble + ", " +
                "valuesInt=" + valuesInt + ", " +
                "valuesString=" + valuesString + ", " +
                "valuesTimestamp=" + valuesTimestamp + ']';
    }


    // @Value
    public record PartitionKey(String assetId, String dataSourceId, int businessDateYear) implements Serializable {
    }

//    @PrimaryKeyColumn(name="asset_id", ordinal = 0, type = PrimaryKeyType.PARTITIONED)
//    String assetId;
//
//    @PrimaryKeyColumn(name="data_source_id", ordinal = 1, type = PrimaryKeyType.PARTITIONED)
//    String dataSourceId;
//
//    @PrimaryKeyColumn(name="business_date_year", ordinal = 2, type = PrimaryKeyType.PARTITIONED)
//    int businessDateYear;
//
//    @PrimaryKeyColumn(name="business_date", ordinal = 3, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
//    LocalDate businessDate;
//
//    @PrimaryKeyColumn(name="system_time", ordinal = 4, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
//    LocalDate systemTime;
//
//    @Column("values_blob")
//    Map<String, byte[]> valuesBlob = new HashMap<>();
//
//    @Column("values_boolean")
//    Map<String, Boolean> valuesBoolean = new HashMap<>();
//
//    @Column("values_double")
//    Map<String, Double> valuesDouble = new HashMap<>();
//
//    @Column("values_int")
//    Map<String, Integer> valuesInt = new HashMap<>();
//
//    @Column("values_text")
//    Map<String, String> valuesString = new HashMap<>();
//
//    @Column("values_timestamp")
//    Map<String, LocalDate> valuesTimestamp = new HashMap<>();
}
