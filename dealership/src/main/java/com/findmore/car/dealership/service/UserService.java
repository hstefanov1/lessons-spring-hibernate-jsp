package com.findmore.car.dealership.service;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.findmore.car.dealership.exception.ServiceException;
import com.findmore.car.dealership.model.User;
import com.findmore.car.dealership.repo.UserRepository;

/**
 * Implementation of {@link User} service.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Service
@Transactional
public class UserService {

	@Autowired
	private UserRepository userRepo;

	/**
	 * Save user.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void saveUser(User user) throws ServiceException {
		if (user == null) {
			throw new ServiceException("User must not be null");
		} else if (user.getId() == null) {
			userRepo.save(user);
		} else if (user.getId() != null) {
			final User userDb = userRepo.findById(user.getId(), User.class);
			if (userDb == null) {
				throw new ServiceException("User " + user.getId() + " not found");
			} else {
				userRepo.update(user);
			}
		}
	}

	/**
	 * Delete an existing user.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void deleteUser(Integer id) throws ServiceException {
		final User u = getUser(id);
		if (u == null) {
			throw new ServiceException("User " + id + " not found");
		} else if (u.getCars() != null && !u.getCars().isEmpty()) {
			throw new ServiceException("User " + id + " has " + u.getCars().size() + " car"
					+ (u.getCars().size() > 1 ? "s" : "") + " assigned");
		} else {
			this.userRepo.delete(id, User.class);
		}
	}

	/**
	 * Get user by ID.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public User getUser(Integer id) throws ServiceException {
		if (id == null) {
			throw new ServiceException("User ID must not be null");
		}
		return this.userRepo.findById(id, User.class);
	}

	/**
	 * Get user by License.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public User getUser(String license) throws ServiceException {
		if (license == null) {
			throw new ServiceException("License must not be null");
		}
		return this.userRepo.findUserByLicense(license);
	}

	/**
	 * Returns all existing users.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<User> getAllUsers() {
		return new ArrayList<>(this.userRepo.findAll(User.class));
	}

	/**
	 * Search users.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<User> fullSearchUsers(String q) throws ServiceException {
		List<User> u = null;
		if (q != null) {
			u = this.userRepo.fullSearch(q.replace("%", ""));
		}
		return u;
	}

}
