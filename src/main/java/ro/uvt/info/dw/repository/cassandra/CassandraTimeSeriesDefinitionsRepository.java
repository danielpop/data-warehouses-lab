package ro.uvt.info.dw.repository.cassandra;

import ro.uvt.info.dw.model.jpa.TimeSeriesDefinition;
import ro.uvt.info.dw.repository.WarehouseRepository;

import javax.persistence.EntityManager;

public class CassandraTimeSeriesDefinitionsRepository extends CassandraWarehouseRepositoryImpl<TimeSeriesDefinition, String> {

    private static WarehouseRepository<TimeSeriesDefinition, String> __instance__ = null;

    public static WarehouseRepository<TimeSeriesDefinition, String> getInstance() {
        if (__instance__ == null) {
            __instance__ = new CassandraTimeSeriesDefinitionsRepository(CassandraEntityManager.getInstance());
        }
        return __instance__;
    }

    public CassandraTimeSeriesDefinitionsRepository(EntityManager em) {
        super(em, TimeSeriesDefinition.class);
    }
}
