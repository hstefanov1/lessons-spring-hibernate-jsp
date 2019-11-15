package com.findmore.car.dealership.component;

import java.util.ArrayList;
import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.findmore.car.dealership.exception.ComponentException;
import com.findmore.car.dealership.exception.ServiceException;
import com.findmore.car.dealership.forms.UserForm;
import com.findmore.car.dealership.model.User;
import com.findmore.car.dealership.service.UserService;
import com.findmore.car.dealership.utils.StringUtils;

/**
 * Useful methods for {@link User}.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Component
public class UserComponent {

	@Autowired
	private UserService userService;

	/**
	 * Returns all existing users in system.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<UserForm> getAllUsers() {
		List<UserForm> listUsers = new ArrayList<>();
		for (User user : this.userService.getAllUsers()) {
			listUsers.add(mergeToUserForm(user));
		}
		return listUsers;
	}

	/**
	 * This method will search for a specific words in all fields from an
	 * {@link User}.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<UserForm> fullSearchCars(String q) {
		List<UserForm> usersForm = new ArrayList<>();
		try {
			List<User> users = this.userService.fullSearchUsers(q);
			if (users != null) {
				for (User user : users) {
					usersForm.add(mergeToUserForm(user));
				}
			}
		} catch (ServiceException e) {
			e.printStackTrace();
		}

		return usersForm;
	}

	/**
	 * Try to find an user by him license code.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public UserForm getUser(String license) {
		UserForm userForm = null;
		if (!StringUtils.isEmpty(license)) {
			try {
				userForm = mergeToUserForm(this.userService.getUser(license));
			} catch (ServiceException e) {
				e.printStackTrace();
			}
		}
		return userForm;
	}

	/**
	 * Check if an user form is valid or not.
	 * 
	 * @throws ComponentException if the object is not valid.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void validateUser(UserForm user, boolean isNew) throws ComponentException {
		if (user == null) {
			throw new ComponentException("User object must not be null");
		}
		final ComponentException errors = new ComponentException("There are invalid fields of User object");

		try {
			if (StringUtils.isEmpty(user.getLicense())) {
				errors.addError("License must not be empty");
			} else if (isNew && this.userService.getUser(user.getLicense().trim()) != null) {
				errors.addError("License " + user.getLicense() + " already exists");
			}
		} catch (ServiceException e) {
			errors.addError("Error on check License: " + e.getMessage());
		}

		if (StringUtils.isEmpty(user.getName())) {
			errors.addError("Name must not be empty");
		}

		try {
			if (isNew) {
				throw new ServiceException(""); // To set user and assigned null
			} else {
				if (user.getId() == null) {
					errors.addError("ID is not valid");
				} else if (this.userService.getUser(user.getId()) == null) {
					errors.addError("ID is not found");
				}

			}
		} catch (ServiceException e) {
			user.setId(null);
			user.setCarsCount(null);
		}

		if (!errors.getErrors().isEmpty()) {
			throw errors;
		}

	}

	/**
	 * Add a new user to the system.
	 * 
	 * @throws ComponentException if could not save.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void addUser(UserForm userForm) throws ComponentException {
		try {
			final User user = mergeToUser(userForm);
			this.userService.saveUser(user);
		} catch (ServiceException e) {
			throw new ComponentException("Error on save object User: " + e.getMessage());
		}
	}

	/**
	 * Update an already existing user.
	 * 
	 * @throws ComponentException if could not save.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void updateUser(UserForm userForm) throws ComponentException {
		try {
			User user = mergeToUser(userForm);
			this.userService.saveUser(user);
		} catch (ServiceException e) {
			throw new ComponentException("Error on save object User: " + e.getMessage());
		}
	}

	/**
	 * As the name shows this method will transform an {@link UserForm} to an
	 * {@link User} object.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	private User mergeToUser(UserForm userForm) throws ServiceException {
		User user = null;
		if (userForm != null) {
			if (userForm.getId() != null) {
				user = this.userService.getUser(userForm.getId());
			}

			if (user == null) {
				user = new User();
			}

			user.setLicense(userForm.getLicense());
			user.setName(userForm.getName());

		}
		return user;
	}

	/**
	 * As the name shows this method will transform an {@link User} to an
	 * {@link UserForm} object.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	private static UserForm mergeToUserForm(User user) {
		UserForm userForm = null;
		if (user != null) {
			userForm = new UserForm();
			userForm.setId(user.getId());
			userForm.setName(user.getName());
			userForm.setLicense(user.getLicense());
			if (user.getCars() != null) {
				userForm.setCarsCount(user.getCars().size());
			}
		}
		return userForm;
	}

}
