package ro.uvt.info.dw.model.jpa;

import lombok.Data;
import lombok.experimental.Accessors;
import ro.uvt.info.dw.model.TemporalEntity;

import javax.persistence.*;
import java.util.Date;
import java.util.Set;

@Entity
@Table(name = "time_series_definition", schema = "pop1@cassandra_pu")
@Data
@Accessors(fluent = true)
public class TimeSeriesDefinition {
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
    private TimeSeriesDefinition.PK key;

    private String name;

    private String description;

    private String publisher;

    private int type;

    private Set<String> attributes;
}
