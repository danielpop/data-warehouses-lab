package ro.uvt.info.dw.repository.cassandra_springdata;

import lombok.RequiredArgsConstructor;
import org.springframework.data.repository.CrudRepository;
import ro.uvt.info.dw.model.TemporalEntity;
import ro.uvt.info.dw.repository.WarehouseRepository;

import java.util.Collections;
import java.util.Comparator;
import java.util.Optional;
import java.util.stream.StreamSupport;

@RequiredArgsConstructor
public class CassandraSDWarehouseRepositoryImpl<E extends TemporalEntity<E>, K>
    implements WarehouseRepository<E, K> {

    private final CrudRepository<E, K> springDataRepository;

    @Override
    public E save(E entity) {
        return springDataRepository.save(entity);
    }

    @Override
    public void delete(E entity) {
        springDataRepository.delete(entity);
    }

    @Override
    public void deleteAll(K partitionKey) {
        // springDataRepository.deleteById(partitionKey);
        throw new UnsupportedOperationException();
    }

    @Override
    public Optional<E> findLatest(K partitionKey) {
        return StreamSupport.stream(findAll(partitionKey).spliterator(), true)
            .max(Comparator.comparing(TemporalEntity::systemTime));
    }

    @Override
    public Iterable<E> findAll(K partitionKey) {
//        return (Iterable<E>) ((AttributesRepository)springDataRepository).findAllById(partitionKey.toString());
        return springDataRepository.findById(partitionKey)
            .map(Collections::singletonList)
            .orElse(Collections.emptyList());
    }

    protected CrudRepository<E, K> springDataRepository() {
        return  this.springDataRepository;
    }
}
