//package ro.uvt.info.dw.repository.cassandra;
//
//import org.junit.Assert;
//import org.junit.Test;
//import ro.uvt.info.dw.model.Attribute;
//import ro.uvt.info.dw.model.DataType;
//
//import java.util.Date;
//import java.util.stream.StreamSupport;
//
//public class AttributeTest {
//
////    private static String CLUSTER_IP  = "10.11.9.138";
////    private static int CLUSTER_PORT = 9042;
////    private static String USER = "cassandra";
////    private static String PASSWORD = "cassandra";
////
////    private static EntityManager em;
//
//    private static final String TEST_ID = "HP(K)";
//    private static final Date TEST_SYSTEM_TIME = new Date();
//
////    //@BeforeClass
////    public static void connectKundera() {
////        // Connect
////        Map<String, Object> props = new HashMap<>();
////        props.put(CassandraConstants.CQL_VERSION, CassandraConstants.CQL_VERSION_3_0);
////        //props.put(CassandraConstants.THRIFT_PORT, "9042");
////
////        EntityManagerFactory emf = Persistence.createEntityManagerFactory("cassandra_pu", props);
////        em = emf.createEntityManager();
////    }
//
////    @Test
////    public void testDatastax() {
////
////        // Connect
////        Cluster cluster = Cluster.builder()
////                .addContactPoint(CLUSTER_IP)
////                .withPort(CLUSTER_PORT)
////                .withAuthProvider(new PlainTextAuthProvider(USER, PASSWORD))
////                .build();
////
////        Session session = cluster.connect();
////        MappingManager manager = new MappingManager(session);
////        Mapper<AttributeFlat> mapper = manager.mapper(AttributeFlat.class);
////
////        // Write
////        AttributeFlat user = new AttributeFlat()
////            .name("Open price")
////            .dataType(0)
////            .description("Open stock price")
////            .id("OP")
////            .systemTime(new Date());
////
////        mapper.save(user);
////
//////        // Read
//////        UserDatastax user = (UserDatastax) mapper.get(uuid);
//////
//////        // Update
//////        UserDatastax user = users.get(uuid);
//////        user.setFirstName(user.getFirstName() + "___u");
//////        user.setLastName(user.getLastName() + "___u");
//////        user.setCity(user.getCity() + "___u");
//////        mapper.save(user);
//////
//////        // Delete
//////        UserDatastax user = users.get(uuid);
//////        mapper.delete(user);
////    }
//
//    @Test
//    public void testKunderaSave() {
//        Attribute attribute = new Attribute()
//            .name("Highest price (Kundera)")
//            .setDataType(DataType.STRING)
//            .description("Highest stock price")
//            .key(new Attribute.PK().id(TEST_ID).systemTime(TEST_SYSTEM_TIME));
//
//        CassandraAttributesRepository.getInstance().save(attribute);
//    }
//
//    @Test
//    public void testKunderaFindLatest() {
//        Attribute attribute = CassandraAttributesRepository.getInstance().findLatest(TEST_ID);
//
//        Assert.assertEquals(TEST_ID, attribute.key().id());
//        Assert.assertEquals(TEST_SYSTEM_TIME, attribute.key().systemTime());
//    }
//
//    @Test
//    public void testKunderaFindAll() {
//        Iterable<Attribute> attributes = CassandraAttributesRepository.getInstance().findAll(TEST_ID);
//        long count = StreamSupport.stream(attributes.spliterator(), true).count();
//        Assert.assertTrue(count > 1);
//    }
//}
