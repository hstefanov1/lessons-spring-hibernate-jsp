package com.findmore.car.dealership.repo;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.findmore.car.dealership.exception.RepositoryException;
import com.findmore.car.dealership.model.Car;

/**
 * Implementation of {@link Car} repository.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Repository
public class CarRepository extends ARepository<Car> {

	@PersistenceContext
	private EntityManager em;

	@Override
	protected EntityManager getEntityManager() {
		return this.em;
	}

	/**
	 * Find a {@link Car} by UUID
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public Car findByUuid(String uuid) throws RepositoryException {
		Car c = null;
		try {
			final Query q = getEntityManager().createQuery("Select t from Car t where uuid = :uuid");
			q.setParameter("uuid", uuid);
			c = (Car) q.getSingleResult();
		} catch (NoResultException e) {

		}
		return c;
	}

	/**
	 * Search for cars.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	@SuppressWarnings("unchecked")
	public List<Car> fullSearch(String q) throws RepositoryException {
		List<Car> cars = null;
		try {
			final Query query = getEntityManager().createQuery(
					"select c from Car c where lower(c.uuid) like(:q) or lower(c.brand) like(:q) or lower(c.model) like(:q) or lower(c.fuel) like(:q)");
			query.setParameter("q", "%" + q.toLowerCase() + "%");
			cars = query.getResultList();
		} catch (NoResultException e) {
		}
		return cars;
	}

}
