package ro.uvt.info.dw.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import ro.uvt.info.dw.mongo.models.DataSource;

public interface MngDataSourcesRepository extends MongoRepository<DataSource, String> {
}
