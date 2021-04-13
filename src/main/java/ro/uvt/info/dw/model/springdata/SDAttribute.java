package ro.uvt.info.dw.model.springdata;

import lombok.Data;
import lombok.experimental.Accessors;
import org.springframework.data.cassandra.core.cql.Ordering;
import org.springframework.data.cassandra.core.cql.PrimaryKeyType;
import org.springframework.data.cassandra.core.mapping.Column;
import org.springframework.data.cassandra.core.mapping.PrimaryKeyColumn;
import org.springframework.data.cassandra.core.mapping.Table;
//import org.springframework.data.mongodb.core.index.CompoundIndex;
//import org.springframework.data.mongodb.core.index.CompoundIndexes;
//import org.springframework.data.mongodb.core.mapping.Document;
//import org.springframework.data.mongodb.core.mapping.Field;
import ro.uvt.info.dw.model.DataType;
import ro.uvt.info.dw.model.TemporalEntity;

import java.util.Date;

//@Document("attribute")
@Table("attribute")
@Data
@Accessors(fluent = true)
//@CompoundIndexes({
//    @CompoundIndex(name = "key", def = "{'key.id' : 1, 'systemTime': 1}")})
public class SDAttribute implements TemporalEntity<SDAttribute> {
    @PrimaryKeyColumn(name="id", ordinal = 0, type = PrimaryKeyType.PARTITIONED)
    private String id;

    @PrimaryKeyColumn(name="system_time", ordinal = 1, type = PrimaryKeyType.CLUSTERED, ordering = Ordering.DESCENDING)
    private Date systemTime;

    @Column
    private String name;

    @Column
    private String description;

    @Column("data_type")
    //@Field("data_type")
    private int dataType;

    public SDAttribute setDataType(DataType dt) {
        this.dataType = dt.ordinal();
        return this;
    }

    public DataType getDataType() {
        return DataType.valueOf(this.dataType);
    }
}
