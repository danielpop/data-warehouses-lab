package ro.uvt.info.dw.repository.cassandra_springdata;

import org.springframework.context.ApplicationContext;
import ro.uvt.info.dw.model.jpa.Asset;
import ro.uvt.info.dw.model.jpa.Attribute;
import ro.uvt.info.dw.model.jpa.TimeSeriesData;
import ro.uvt.info.dw.model.jpa.TimeSeriesDefinition;
import ro.uvt.info.dw.model.springdata.SDAttribute;
import ro.uvt.info.dw.repository.WarehouseRepository;
import ro.uvt.info.dw.repository.WarehouseRepositoryFactory;

import java.util.HashMap;
import java.util.Map;

public class CassandraSDWarehouseRepositoryFactory implements WarehouseRepositoryFactory {

    public static WarehouseRepositoryFactory instance(ApplicationContext context) {
        return new CassandraSDWarehouseRepositoryFactory(context);
    }

    private Map<Class, WarehouseRepository> repos = new HashMap<>();

    private CassandraSDWarehouseRepositoryFactory(
            ApplicationContext context) {

        repos.put(
            Asset.class,
            new CassandraSDWarehouseRepositoryImpl(context.getBean(AssetsRepository.class)));
        repos.put(
            SDAttribute.class,
            new SDAttributesRepositoy(context.getBean(AttributesRepository.class)));
            // new CassandraSDWarehouseRepositoryImpl(context.getBean(AttributesRepository.class)));
        repos.put(
            TimeSeriesData.class,
            new CassandraSDWarehouseRepositoryImpl(context.getBean(TimeSeriesDataRepository.class)));
        repos.put(
            TimeSeriesDefinition.class,
            new CassandraSDWarehouseRepositoryImpl(context.getBean(TimeSeriesDefinitionsRepository.class)));
    }

    @Override
    @SuppressWarnings("unchecked")
    public <E, K> WarehouseRepository<E, K> getRepository(Class<E> cls) {
        return repos.get(cls);
    }

    @Override
    public void shutdown() {
    }
}
