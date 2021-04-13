package ro.uvt.info.dw.repository;

import java.util.Optional;

public interface WarehouseRepository<E, K> {

    E save(E entity);

    void delete(E entity);

    void deleteAll(K partitionKey);

    Optional<E> findLatest(K partitionKey);

    Iterable<E> findAll(K partitionKey);
}
