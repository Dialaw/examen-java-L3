package sn.dev.repositories;

import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;

import java.util.List;
import java.util.Optional;

public abstract class GenericRepository<T, ID> {
    protected EntityManagerFactory emf = Persistence.createEntityManagerFactory("employeePU");
    protected Class<T> entityClass;

    public GenericRepository(Class<T> entityClass) {
        this.entityClass = entityClass;
    }

    public T save(T entity) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        T saved = em.merge(entity);
        em.getTransaction().commit();
        em.close();
        return saved;
    }

    public Optional<T> findById(ID id) {
        EntityManager em = emf.createEntityManager();
        T entity = em.find(entityClass, id);
        em.close();
        return Optional.ofNullable(entity);
    }

    public List<T> findAll() {
        EntityManager em = emf.createEntityManager();
        List<T> entities = em.createQuery("SELECT e FROM " + entityClass.getSimpleName() + " e", entityClass).getResultList();
        em.close();
        return entities;
    }

    public void delete(T entity) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.remove(em.contains(entity) ? entity : em.merge(entity));
        em.getTransaction().commit();
        em.close();
    }

    public void deleteById(ID id) {
        findById(id).ifPresent(this::delete);
    }
}