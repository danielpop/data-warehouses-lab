package ro.uvt.info.dw.repository;

public interface WarehouseRepositoryFactory {

    <E, K> WarehouseRepository<E, K> getRepository(Class<E> cls);

    void shutdown();
}
