package ro.uvt.info.dw.repository.cassandra;

import ro.uvt.info.dw.model.jpa.Asset;
import ro.uvt.info.dw.repository.WarehouseRepository;

import javax.persistence.EntityManager;

public class CassandraAssetsRepository extends CassandraWarehouseRepositoryImpl<Asset, String> {

    private static WarehouseRepository<Asset, String> __instance__ = null;

    public static WarehouseRepository<Asset, String> getInstance() {
        if (__instance__ == null) {
            __instance__ = new CassandraAssetsRepository(CassandraEntityManager.getInstance());
        }
        return __instance__;
    }

    public CassandraAssetsRepository(EntityManager em) {
        super(em, Asset.class);
    }
}
