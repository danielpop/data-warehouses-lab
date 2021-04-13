package ro.uvt.info.dw.repository.cassandra.unused;

import ro.uvt.info.dw.model.unused.TimeSeriesDataOld;
import ro.uvt.info.dw.repository.WarehouseRepository;
import ro.uvt.info.dw.repository.cassandra.CassandraEntityManager;
import ro.uvt.info.dw.repository.cassandra.CassandraWarehouseRepositoryImpl;

import javax.persistence.EntityManager;

public class CassandraTimeSeriesDataRepositoryOld extends CassandraWarehouseRepositoryImpl<TimeSeriesDataOld, String> {

    private static WarehouseRepository<TimeSeriesDataOld, String> __instance__ = null;

    public static WarehouseRepository<TimeSeriesDataOld, String> getInstance() {
        if (__instance__ == null) {
            __instance__ = new CassandraTimeSeriesDataRepositoryOld(CassandraEntityManager.getInstance());
        }
        return __instance__;
    }

    public CassandraTimeSeriesDataRepositoryOld(EntityManager em) {
        super(em, TimeSeriesDataOld.class);
    }
}
