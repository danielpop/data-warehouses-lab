//package ro.uvt.info.dw.repository.mongo;
//
//import org.bson.Document;
//import org.junit.Assert;
//import org.junit.Test;
//import ro.uvt.info.dw.model.Attribute;
//import ro.uvt.info.dw.model.DataType;
//
//import java.util.Date;
//
//public class MongoHelperTest {
//
//    @Test
//    public void testNullEntityToDocument() {
//        Attribute expected = null;
//        Document d = MongoHelper.entityToDocument(expected, Attribute.class);
//        Attribute actual = MongoHelper.documentToEntity(d, Attribute.class);
//
//        Assert.assertEquals(expected, actual);
//    }
//
//    @Test(expected = IllegalArgumentException.class)
//    public void testClassNotSpecified1() {
//        MongoHelper.entityToDocument("", null);
//    }
//
//    @Test(expected = IllegalArgumentException.class)
//    public void testClassNotSpecified2() {
//        MongoHelper.documentToEntity(new Document(), null);
//    }
//
//    @Test
//    public void testEntityToDocument() {
//        String TEST_ID =  "test";
//        Date TEST_SYSTEM_TIME = new Date();
//
//        Attribute expected = new Attribute()
//            .name("Highest price (Kundera)")
//            .setDataType(DataType.STRING)
//            .description("Highest stock price")
//            .key(new Attribute.PK().id(TEST_ID).systemTime(TEST_SYSTEM_TIME));
//
//        Document d = MongoHelper.entityToDocument(expected, Attribute.class);
//        Attribute actual = MongoHelper.documentToEntity(d, Attribute.class);
//
//        Assert.assertEquals(expected, actual);
//    }
//
//}
