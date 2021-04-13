package ro.uvt.info.dw.model.jpa;

import lombok.Data;
import lombok.experimental.Accessors;
import ro.uvt.info.dw.model.DataType;
import ro.uvt.info.dw.model.TemporalEntity;

import javax.persistence.*;
import java.util.Date;

@Entity
@Table(name = "attribute", schema = "pop1@cassandra_pu")
@Data
@Accessors(fluent = true)
public class Attribute {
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
    private Attribute.PK key;

    private String name;

    private String description;

    @Column(name = "data_type")
    private int dataType;

    public Attribute setDataType(DataType dt) {
        this.dataType = dt.ordinal();
        return this;
    }

    public DataType getDataType() {
        return DataType.valueOf(this.dataType);
    }
}
