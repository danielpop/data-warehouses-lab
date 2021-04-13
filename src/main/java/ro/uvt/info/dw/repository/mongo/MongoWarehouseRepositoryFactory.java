package ro.uvt.info.dw.repository.mongo;

import com.mongodb.MongoClient;
import com.mongodb.MongoClientOptions;
import com.mongodb.MongoCredential;
import com.mongodb.ServerAddress;
import com.mongodb.client.MongoDatabase;
import ro.uvt.info.dw.model.jpa.Asset;
import ro.uvt.info.dw.model.jpa.Attribute;
import ro.uvt.info.dw.model.jpa.TimeSeriesData;
import ro.uvt.info.dw.model.jpa.TimeSeriesDefinition;
import ro.uvt.info.dw.repository.WarehouseRepository;
import ro.uvt.info.dw.repository.WarehouseRepositoryFactory;

import java.util.Arrays;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

public final class MongoWarehouseRepositoryFactory implements WarehouseRepositoryFactory {

    private static final String DATABASE_NAME = "pop1";

    private final MongoClient client;

    private final Map<Class, WarehouseRepository> repos = new HashMap<>();

    public static WarehouseRepositoryFactory instance() {
        return new MongoWarehouseRepositoryFactory();
    }

    private MongoWarehouseRepositoryFactory( ) {
        client = connect();

        final MongoDatabase database = client.getDatabase(DATABASE_NAME);

        repos.put(
            Asset.class,
            new MongoWarehouseRepositoryImpl<Asset, String>(database, Asset.class));
        repos.put(
            Attribute.class,
            new MongoWarehouseRepositoryImpl<Attribute, String>(database, Attribute.class));
        repos.put(
            TimeSeriesData.class,
            new MongoWarehouseRepositoryImpl<TimeSeriesData, String>(database, TimeSeriesData.class));
        repos.put(
            TimeSeriesDefinition.class,
            new MongoWarehouseRepositoryImpl<TimeSeriesDefinition, String>(database, TimeSeriesDefinition.class));
    }


    @Override
    @SuppressWarnings("unchecked")
    public <E, K> WarehouseRepository<E, K> getRepository(Class<E> cls) {
        return repos.get(cls);
    }

    @Override
    public void shutdown() {
        client.close();
    }

    private static MongoClient connect() {
        final List<ServerAddress> seedList = Arrays.asList(
            new ServerAddress("dwcluster-shard-00-00-e74rs.mongodb.net", 27017),
            new ServerAddress("dwcluster-shard-00-01-e74rs.mongodb.net", 27017),
            new ServerAddress("dwcluster-shard-00-02-e74rs.mongodb.net", 27017));

        final MongoCredential credential = MongoCredential.createScramSha1Credential(
            "admin",
            "admin",
            "LEQUJetpNDUaSw3".toCharArray());

        // For the construction operation options, you can configure options besides the requiredReplicaSetName attribute based on your needs, but the default parameters are sufficient in most scenarios.
        final MongoClientOptions options = MongoClientOptions.builder()
            .socketTimeout(30000)
            .connectionsPerHost(1)
            .sslEnabled(true)
            .build();

        return new MongoClient(seedList, credential, options);
    }
}
