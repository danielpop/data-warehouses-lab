package ro.uvt.info.dw.repository.cassandra;

import com.impetus.client.cassandra.common.CassandraConstants;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.util.HashMap;
import java.util.Map;

public class CassandraEntityManager {

    private static EntityManager __instance__ = null;

    public static final String DEFAULT_PU = "cassandra_pu";
//    public static final String MONGO_PU = "mongo_pu";

    public static EntityManager getInstance( ) {
        return getCassandraInstance();
    }

    public static EntityManager getCassandraInstance( ) {
        if (__instance__ == null) {
            // Connect
            Map<String, Object> props = new HashMap<>();
            props.put(CassandraConstants.CQL_VERSION, CassandraConstants.CQL_VERSION_3_0);

            EntityManagerFactory emf = Persistence.createEntityManagerFactory(DEFAULT_PU, props);
            __instance__ = emf.createEntityManager();
        }

        return __instance__;
    }

//    public static EntityManager getMongoInstance( ) {
//        if (__instance__ == null) {
//            // Connect
//            Map<String, Object> props = new HashMap<>();
//            props.put("javax.persistence.provider", "ro.uvt.info.dw.repository.mongo.MongoAtlasProvider");
//
//            EntityManagerFactory emf = Persistence.createEntityManagerFactory(MONGO_PU, props);
//            __instance__ = emf.createEntityManager();
//        }
//
//        return __instance__;
//    }
}
