//package ro.uvt.info.dw;
//
//import com.mongodb.*;
//import com.mongodb.client.MongoCollection;
//import com.mongodb.client.MongoDatabase;
//import org.bson.Document;
//import ro.uvt.info.dw.model.DataType;
//import ro.uvt.info.dw.model.jpa.Attribute;
//
//import java.util.ArrayList;
//import java.util.Date;
//import java.util.List;
//
//public class MongoTest2 {
//
//    public static void main(String[] atgs) {
//        //testInsert("abc");
//        //testQuery("abc");
//    }
//
//    public static void testQuery(String name) {
//        try(MongoClient mongoClient = connect()) {
//            MongoDatabase database = mongoClient.getDatabase("pop1");
//            MongoCollection collection = database.getCollection("attribute");
//
//            BasicDBObject key = new BasicDBObject();
//            key.put("id", name);
//            BasicDBObject whereQuery = new BasicDBObject();
//            //whereQuery.put("key", key);
//            whereQuery.put("key.id", name);
//
//            Iterable<Object> records = collection.find(whereQuery); //, Attribute.class);
//
//            records.forEach(System.out::println);
//        }
//        catch(Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    public static void testInsert(String name) {
//        final String TEST_ID = "HP(K)";
//        final Date TEST_SYSTEM_TIME = new Date();
//
//        Attribute attribute = new Attribute()
//                .name("name_"+name)
//                .setDataType(DataType.STRING)
//                .description("Highest stock price")
//                .key(new Attribute.PK().id(name).systemTime(TEST_SYSTEM_TIME));
//
//        try(MongoClient mongoClient = connect()) {
//
//            MongoDatabase database = mongoClient.getDatabase("pop1");
//            MongoCollection collection = database.getCollection("attribute");
//
//            Document key = new Document()
//                .append("id", attribute.key().id())
//                .append("system_time", attribute.key().systemTime());
//
//            Document document = new Document()
//                .append("key", key)
//                .append("name", attribute.name())
//                .append("description", attribute.description())
//                .append("data_type", attribute.dataType());
//
//            collection
//                .withWriteConcern(WriteConcern.ACKNOWLEDGED)
//                .insertOne(document);
//        }
//        catch(Exception e) {
//            e.printStackTrace();
//        }
//    }
//
//    private static MongoClient connect() {
//        ServerAddress seed1 = new ServerAddress("dwcluster-shard-00-00-e74rs.mongodb.net", 27017);
//        ServerAddress seed2 = new ServerAddress("dwcluster-shard-00-01-e74rs.mongodb.net", 27017);
//        ServerAddress seed3 = new ServerAddress("dwcluster-shard-00-02-e74rs.mongodb.net", 27017);
//
//        // Construct the Seed list.
//        List<ServerAddress> seedList = new ArrayList<>();
//        seedList.add(seed1);
//        seedList.add(seed2);
//        seedList.add(seed3);
//
//        // Construct authentication information.
//        List<MongoCredential> credentials = new ArrayList<MongoCredential>();
//        credentials.add(
//            MongoCredential.createScramSha1Credential(
//                "admin",
//                "admin",
//                "LEQUJetpNDUaSw3".toCharArray()));
//
//        // For the construction operation options, you can configure options besides the requiredReplicaSetName attribute based on your needs, but the default parameters are sufficient in most scenarios.
//        MongoClientOptions options = MongoClientOptions.builder()
//            .socketTimeout(30000)
//            .connectionsPerHost(1)
//            .sslEnabled(true)
//            .maxConnectionIdleTime(6000)
//            .build();
//
//        return new MongoClient(seedList, credentials, options);
//    }
//}
