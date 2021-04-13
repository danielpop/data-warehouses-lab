//package ro.uvt.info.dw.repository.mongo;
//
//import org.junit.Assert;
//import org.junit.Before;
//import org.junit.BeforeClass;
//import org.junit.Test;
//import ro.uvt.info.dw.model.Attribute;
//import ro.uvt.info.dw.model.DataType;
//import ro.uvt.info.dw.repository.WarehouseRepository;
//import ro.uvt.info.dw.repository.WarehouseRepositoryFactory;
//
//import java.util.Collection;
//import java.util.Date;
//import java.util.stream.Collectors;
//import java.util.stream.StreamSupport;
//
//public class MongoRepositoryTest {
//
//    private static WarehouseRepositoryFactory factory;
//
//    private WarehouseRepository<Attribute, String> repository;
//
//    @BeforeClass
//    public static void connectToDatabase() {
//        factory = MongoWarehouseRepositoryFactory.instance();
//    }
//
//    @Before
//    public void setup() {
//        repository = factory.getRepository(Attribute.class);
//    }
//
//    @Test
//    public void testSave() {
//        final Date TEST_SYSTEM_TIME = new Date();
//        final String name = "New Abc";
//
//        Attribute attribute = new Attribute()
//            .name("name_"+name)
//            .setDataType(DataType.STRING)
//            .description("Highest stock price")
//            .key(new Attribute.PK().id(name).systemTime(TEST_SYSTEM_TIME));
//
//        Attribute saved = repository.save(attribute);
//
//        Assert.assertEquals(attribute, saved);
//}
//
//    @Test
//    public void testFindAll() {
//        final String name = "New Abc";
//
//        final Iterable<Attribute> attributes = repository.findAll(name);
//        Collection<Attribute> list = StreamSupport
//            .stream(attributes.spliterator(), false)
//            .collect(Collectors.toList());
//
//        attributes.forEach(System.out::println);
//
//        Assert.assertFalse(list.isEmpty());
//    }
//
//    @Test
//    public void testFindLatest() {
//        final String name = "New Abc";
//
//        Attribute attribute = repository.findLatest(name);
//
//        Assert.assertNotNull(attribute);
//
//        System.out.println(attribute);
//    }
//}
