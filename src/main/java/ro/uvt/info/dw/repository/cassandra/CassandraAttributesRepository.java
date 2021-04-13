package ro.uvt.info.dw.repository.cassandra;

import ro.uvt.info.dw.model.jpa.Attribute;
import ro.uvt.info.dw.repository.WarehouseRepository;

import javax.persistence.EntityManager;

public class CassandraAttributesRepository extends CassandraWarehouseRepositoryImpl<Attribute, String> {

    private static WarehouseRepository<Attribute, String> instance = null;

    public static WarehouseRepository<Attribute, String> getInstance() {
        if (instance == null) {
            instance = new CassandraAttributesRepository(CassandraEntityManager.getInstance());
        }
        return instance;
    }

    public CassandraAttributesRepository(EntityManager em) {
        super(em, Attribute.class);
    }
}
