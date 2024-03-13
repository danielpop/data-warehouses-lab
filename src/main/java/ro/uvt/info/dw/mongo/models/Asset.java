package ro.uvt.info.dw.mongo.models;

import org.springframework.data.mongodb.core.index.CompoundIndex;
import org.springframework.data.mongodb.core.mapping.Document;

import java.time.LocalDate;
import java.util.HashMap;
import java.util.Map;

@Document("asset")
@CompoundIndex(name = "key", def = "{'id' : 1, 'systemTime': -1}")
public record Asset (
    String id,

    LocalDate systemTime,

    String name,

    String description,

    Map<String, String> attributes) {
}
