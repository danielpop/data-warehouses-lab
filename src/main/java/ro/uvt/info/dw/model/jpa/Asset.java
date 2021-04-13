package ro.uvt.info.dw.model.jpa;

import lombok.Data;
import lombok.experimental.Accessors;
import ro.uvt.info.dw.model.TemporalEntity;

import javax.persistence.*;
import java.util.Date;
import java.util.HashMap;
import java.util.Map;

@Entity
@Table(name = "asset", schema = "pop1@cassandra_pu")
@Data
@Accessors(fluent = true)
public class Asset {
    @Embeddable
    @Data
    @Accessors(fluent = true)
    public static class PK  implements TemporalEntity<PK> {
        @Column
        private String id;

        @Column(name = "system_time")
        private Date systemTime;
    }

    @EmbeddedId
    private Asset.PK key;

    @Column(name = "values_blob")
    private Map<String, byte[]> valuesBlob = new HashMap<>();

    @Column(name = "values_boolean")
    private Map<String, Boolean> valuesBoolean = new HashMap<>();

    @Column(name = "values_double")
    private Map<String, Double> valuesDouble = new HashMap<>();

    @Column(name = "values_int")
    private Map<String, Integer> valuesInteger = new HashMap<>();

    @Column(name = "values_text")
    private Map<String, String> valuesText = new HashMap<>();

    @Column(name = "values_timestamp")
    private Map<String, Date> valuesDate = new HashMap<>();
}
