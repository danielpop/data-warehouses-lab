package ro.uvt.info.dw.repository.cassandra_springdata;

import org.springframework.data.repository.CrudRepository;
import ro.uvt.info.dw.model.TemporalEntity;
import ro.uvt.info.dw.model.springdata.SDAttribute;

import java.util.Comparator;
import java.util.Optional;
import java.util.stream.Collectors;
import java.util.stream.StreamSupport;

public class SDAttributesRepositoy extends
        CassandraSDWarehouseRepositoryImpl<SDAttribute, String> {

    public SDAttributesRepositoy(CrudRepository<SDAttribute, String> r) {
        super(r);
    }

    @Override
    public Iterable<SDAttribute> findAll(String partitionKey) {
        return StreamSupport.stream(((AttributesRepository)springDataRepository())
                .findAllById(partitionKey).spliterator(), true)
                .collect(Collectors.toList());
    }

    @Override
    public Optional<SDAttribute> findLatest(String partitionKey) {
        return Optional.of(((AttributesRepository)springDataRepository()).findLatest(partitionKey).iterator().next());
    }
}
