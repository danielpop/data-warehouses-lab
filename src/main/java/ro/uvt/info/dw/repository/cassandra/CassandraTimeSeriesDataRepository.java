package ro.uvt.info.dw.repository.cassandra;

import ro.uvt.info.dw.model.jpa.TimeSeriesData;
import ro.uvt.info.dw.repository.WarehouseRepository;

import javax.persistence.EntityManager;

public class CassandraTimeSeriesDataRepository extends CassandraWarehouseRepositoryImpl<TimeSeriesData, TimeSeriesData.PartitionKey> {

    private static WarehouseRepository<TimeSeriesData, TimeSeriesData.PartitionKey> __instance__ = null;

    public static WarehouseRepository<TimeSeriesData, TimeSeriesData.PartitionKey> getInstance() {
        if (__instance__ == null) {
            __instance__ = new CassandraTimeSeriesDataRepository(CassandraEntityManager.getInstance());
        }
        return __instance__;
    }

    public CassandraTimeSeriesDataRepository(EntityManager em) {
        super(em, TimeSeriesData.class);
    }
}
