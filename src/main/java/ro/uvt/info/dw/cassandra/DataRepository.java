package ro.uvt.info.dw.cassandra;

import org.springframework.data.cassandra.repository.CassandraRepository;
import ro.uvt.info.dw.cassandra.models.Data;

public interface DataRepository extends CassandraRepository<Data, Data.PartitionKey> {
}
