package ro.uvt.info.dw.mongo;

import org.springframework.data.mongodb.repository.MongoRepository;
import org.springframework.data.mongodb.repository.Query;
import ro.uvt.info.dw.mongo.models.Asset;

import java.util.Optional;

public interface MngAssetsRepository extends MongoRepository<Asset, String> {
    @Query("{name:'?0'}")
    Optional<Asset> findByName(String name);
}
