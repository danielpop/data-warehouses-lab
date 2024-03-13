package ro.uvt.info.dw.cassandra;

import org.springframework.data.cassandra.repository.CassandraRepository;
import ro.uvt.info.dw.cassandra.models.DataSource;

public interface DataSourcesRepository extends CassandraRepository<DataSource, String> {
}
