package ro.uvt.info.dw.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import ro.uvt.info.dw.mongo.models.Data;

public interface MngDataRepository extends MongoRepository<Data, Data.PartitionKey> {
}
