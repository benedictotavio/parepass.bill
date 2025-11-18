package br.com.parepass.bill.repository;

public interface IRepository<T, V> {
    T save(T entity);
    T findById(V id);
    void delete(T entity);
    void deleteById(V id);
    T update(T entity);
}
