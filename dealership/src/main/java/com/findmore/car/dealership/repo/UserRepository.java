package com.findmore.car.dealership.repo;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.NoResultException;
import javax.persistence.PersistenceContext;
import javax.persistence.Query;

import org.springframework.stereotype.Repository;

import com.findmore.car.dealership.exception.RepositoryException;
import com.findmore.car.dealership.model.Car;
import com.findmore.car.dealership.model.User;

/**
 * Implementation of {@link Car} repository.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Repository
public class UserRepository extends ARepository<User> {

	@PersistenceContext
	private EntityManager em;

	@Override
	protected EntityManager getEntityManager() {
		return this.em;
	}

	/**
	 * Search for users.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	@SuppressWarnings("unchecked")
	public List<User> fullSearch(String q) throws RepositoryException {
		List<User> users = null;
		try {
			final Query query = getEntityManager()
					.createQuery("select u from User u where lower(u.name) like(:q) or lower(u.license) like(:q)");
			query.setParameter("q", "%" + q.toLowerCase() + "%");
			users = query.getResultList();
		} catch (NoResultException e) {
		}
		return users;
	}

	/**
	 * Find an {@link User} by License code.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public User findUserByLicense(String license) throws RepositoryException {
		User u = null;
		try {
			final Query q = getEntityManager().createQuery("Select u from User u where license = :license");
			q.setParameter("license", license);
			u = (User) q.getSingleResult();
		} catch (NoResultException e) {
		}
		return u;
	}
}
