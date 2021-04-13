package ro.uvt.info.dw.repository.cassandra;

import ro.uvt.info.dw.model.jpa.Asset;
import ro.uvt.info.dw.model.jpa.Attribute;
import ro.uvt.info.dw.model.jpa.TimeSeriesData;
import ro.uvt.info.dw.model.jpa.TimeSeriesDefinition;
import ro.uvt.info.dw.repository.WarehouseRepository;
import ro.uvt.info.dw.repository.WarehouseRepositoryFactory;

import java.util.HashMap;
import java.util.Map;

public class CassandraWarehouseRepositoryFactory implements WarehouseRepositoryFactory {

    public static WarehouseRepositoryFactory instance() {
        return new CassandraWarehouseRepositoryFactory();
    }

    private Map<Class, WarehouseRepository> repos = new HashMap<>();

    private CassandraWarehouseRepositoryFactory( ) {
        repos.put(
            Asset.class,
            CassandraAssetsRepository.getInstance());
        repos.put(
            Attribute.class,
            CassandraAttributesRepository.getInstance());
        repos.put(
            TimeSeriesData.class,
            CassandraTimeSeriesDataRepository.getInstance());
        repos.put(
            TimeSeriesDefinition.class,
            CassandraTimeSeriesDefinitionsRepository.getInstance());
    }


    @Override
    @SuppressWarnings("unchecked")
    public <E, K> WarehouseRepository<E, K> getRepository(Class<E> cls) {
        return repos.get(cls);
    }

    @Override
    public void shutdown() {
        CassandraEntityManager.getInstance().close();
    }
}
