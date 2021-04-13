package ro.uvt.info.dw.repository.cassandra_springdata;

import com.datastax.driver.core.ConsistencyLevel;
import org.springframework.data.cassandra.repository.CassandraRepository;
import org.springframework.data.cassandra.repository.Consistency;
import org.springframework.data.cassandra.repository.Query;
import org.springframework.data.util.Streamable;
import org.springframework.stereotype.Repository;
import ro.uvt.info.dw.model.springdata.SDAttribute;

import java.util.Optional;

@Repository
interface AttributesRepository extends CassandraRepository<SDAttribute, String> {
//    @Query("select * from attribute where id = ?1")
//    @Consistency(ConsistencyLevel.LOCAL_ONE)
    Iterable<SDAttribute> findAllById(String name);

    @Query("select * from attribute where id = ?0 order by system_time desc limit 1")
    @Consistency(ConsistencyLevel.LOCAL_ONE)
    Iterable<SDAttribute> findLatest(String id);
}

@Repository
interface AssetsRepository extends CassandraRepository<SDAttribute, String> {
}

@Repository
interface TimeSeriesDefinitionsRepository extends CassandraRepository<SDAttribute, String> {
}

@Repository
interface TimeSeriesDataRepository extends CassandraRepository<SDAttribute, String> {
}
