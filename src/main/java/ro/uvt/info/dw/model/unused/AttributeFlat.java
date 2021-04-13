package ro.uvt.info.dw.model.unused;

import com.datastax.driver.mapping.annotations.Column;
import com.datastax.driver.mapping.annotations.PartitionKey;
import com.datastax.driver.mapping.annotations.Table;
import lombok.Data;
import lombok.experimental.Accessors;

import java.util.Date;

// This classes uses Datastax annotations
@Table(name = "attribute", keyspace = "pop1")
@Data
@Accessors(fluent = true)
public class AttributeFlat {
    @PartitionKey
    private String id;

    @Column(name = "system_time")
    private Date systemTime;

    private String name;

    private String description;

    @Column(name = "data_type")
    private int dataType;
}
