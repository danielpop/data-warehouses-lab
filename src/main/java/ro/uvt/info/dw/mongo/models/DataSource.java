package ro.uvt.info.dw.mongo.models;

import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;
import org.springframework.data.mongodb.core.mapping.Field;

import java.time.LocalDate;
import java.util.Set;

@Document("data_source")
@CompoundIndex(name = "key", def = "{'id' : 1, 'systemTime': -1}")
public record DataSource(
    String id,

    @Field("system_time")
    LocalDate systemTime,

    String name,

    String description,

    Set<String> attributes) {
}

