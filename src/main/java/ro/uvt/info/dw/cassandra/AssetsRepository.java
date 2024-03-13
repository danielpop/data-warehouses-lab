package ro.uvt.info.dw.cassandra;

import org.springframework.data.cassandra.repository.CassandraRepository;
import ro.uvt.info.dw.cassandra.models.Asset;

public interface AssetsRepository extends CassandraRepository<Asset, String> {
}
