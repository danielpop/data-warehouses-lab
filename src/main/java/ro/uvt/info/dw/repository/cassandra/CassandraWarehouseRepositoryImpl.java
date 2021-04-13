package ro.uvt.info.dw.repository.cassandra;

import lombok.AllArgsConstructor;
import ro.uvt.info.dw.repository.WarehouseRepository;

import javax.persistence.EntityManager;
import java.util.Optional;

@AllArgsConstructor
public class CassandraWarehouseRepositoryImpl<E /*extends javax.persistence.Entity*/, K>  implements WarehouseRepository<E, K> {

    private final EntityManager em;

    private final Class<E> clazz;

    @Override
    public E save(E entity) {
        em.persist(entity);
        return entity;
    }

    @Override
    public void delete(E entity) {
        em.detach(entity);
    }

    @Override
    public void deleteAll(K partitionKey) {
        em.createQuery("DELETE FROM " + clazz.getSimpleName() + " x WHERE x.key.id = :id", clazz)
            .setParameter("id", partitionKey)
            .executeUpdate();
    }

    @Override
    public Optional<E> findLatest(K partitionKey) {
        try {
            return Optional.of(findAll(partitionKey).iterator().next());
        }
        catch (Exception e) {
            return Optional.empty();
        }
    }

    @Override
    public Iterable<E> findAll(K partitionKey) {
        return em.createQuery("SELECT x FROM " + clazz.getSimpleName() + " x WHERE x.key.id = :id", clazz)
            .setParameter("id", partitionKey)
            .getResultList();
    }
}
