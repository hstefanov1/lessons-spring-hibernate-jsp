package com.findmore.car.dealership.repo;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.Query;

import com.findmore.car.dealership.exception.RepositoryException;

/**
 * A simple and abstract repository layer with the most used methods.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
abstract class ARepository<T> {

	protected abstract EntityManager getEntityManager();

	/**
	 * Save a new instance to database.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void save(T t) throws RepositoryException {
		if (t != null) {
			getEntityManager().persist(t);
		}
	}

	/**
	 * Update an already existing instance.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public T update(T t) throws RepositoryException {
		if (t != null) {
			t = getEntityManager().merge(t);
		}
		return t;
	}

	/**
	 * Delete an instance from database.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void delete(Integer id, Class<T> clazz) throws RepositoryException {
		if (id != null && clazz != null) {
			final EntityManager em = getEntityManager();
			final T t = em.find(clazz, id);
			if (t != null) {
				em.remove(t);
			}
		}
	}

	/**
	 * Returns all instances from database.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	@SuppressWarnings("unchecked")
	public List<T> findAll(Class<T> clazz) {
		List<T> list = null;
		if (clazz != null) {
			list = getEntityManager().createQuery("Select t from " + clazz.getSimpleName() + " t order by id desc")
					.getResultList();
		}
		return list;
	}

	/**
	 * Find and return an instance by ID.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	@SuppressWarnings("unchecked")
	public T findById(Integer id, Class<T> clazz) throws RepositoryException {
		T t = null;
		if (id != null && clazz != null) {
			final Query q = getEntityManager()
					.createQuery("Select t from " + clazz.getSimpleName() + " t where id = :id");
			q.setParameter("id", id);
			t = (T) q.getSingleResult();
		}
		return t;
	}
}
