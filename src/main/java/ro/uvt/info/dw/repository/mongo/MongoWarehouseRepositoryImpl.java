package ro.uvt.info.dw.repository.mongo;

import com.mongodb.WriteConcern;
import com.mongodb.client.MongoCollection;
import com.mongodb.client.MongoDatabase;
import lombok.AllArgsConstructor;
import org.apache.commons.lang.StringUtils;
import org.bson.Document;
import ro.uvt.info.dw.repository.WarehouseRepository;

import java.util.Iterator;
import java.util.Optional;

@AllArgsConstructor
public class MongoWarehouseRepositoryImpl<E /*extends javax.persistence.Entity*/, K>
        implements WarehouseRepository<E, K> {

    private final MongoDatabase em;

    private final Class<E> clsE;

    @Override
    public E save(E entity) {
        Document doc = entityToDocument(entity);
        MongoCollection<Document> collection = getCollection();
        collection
            .withWriteConcern(WriteConcern.ACKNOWLEDGED)
            .insertOne(doc);
        return entity;
    }

    @Override
    public void delete(E entity) {
        Document doc = entityToDocument(entity);
        MongoCollection<Document> collection = getCollection();
        collection.deleteOne(doc);
    }

    @Override
    public void deleteAll(K partitionKey) {
//        em.createQuery("DELETE FROM " + clazz.getSimpleName() + " x WHERE x.key.id = :id", clazz)
//            .setParameter("id", partitionKey)
//            .executeUpdate();

        Document query = new Document();
        query.append(MongoHelper.getPartitionKeyField(clsE), partitionKey);
        MongoCollection<Document> collection = getCollection();
        collection.deleteMany(query);
    }

    @Override
    public Optional<E> findLatest(K partitionKey) {
        Iterator<E> i = findAll(partitionKey).iterator();
        return i.hasNext() ? Optional.of(i.next()) : Optional.empty();
    }

    @Override
    public Iterable<E> findAll(K partitionKey) {
//        return em.createQuery("SELECT x FROM " + clazz.getSimpleName() + " x WHERE x.key.id = :id", clazz)
//            .setParameter("id", partitionKey)
//            .getResultList();

        Document query = new Document();
        query.append(MongoHelper.getPartitionKeyField(clsE), partitionKey);
        MongoCollection<Document> collection = getCollection();
        return collection.find(query).map(this::documentToEntity);
    }

    private MongoCollection<Document> getCollection() {
        String tableName = clsE.getSimpleName().toLowerCase();
        if (clsE.isAnnotationPresent(javax.persistence.Table.class)) {
            javax.persistence.Table annotation = clsE.getAnnotation(javax.persistence.Table.class);
            tableName = (annotation != null) && StringUtils.isNotBlank(annotation.name()) ? annotation.name() : tableName;
        }
        return em.getCollection(tableName);
    }

    private Document entityToDocument(E entity) {
        return MongoHelper.entityToDocument(entity, clsE);
    }

    private E documentToEntity(Document doc) {
        return MongoHelper.documentToEntity(doc, clsE);
    }

}
