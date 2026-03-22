package com.findmore.car.dealership.component;

import java.util.ArrayList;
import java.util.Date;
import java.util.List;
import java.util.regex.Matcher;
import java.util.regex.Pattern;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Component;

import com.findmore.car.dealership.enums.FuelEnum;
import com.findmore.car.dealership.exception.ComponentException;
import com.findmore.car.dealership.exception.ServiceException;
import com.findmore.car.dealership.forms.CarForm;
import com.findmore.car.dealership.model.Car;
import com.findmore.car.dealership.model.User;
import com.findmore.car.dealership.service.CarService;
import com.findmore.car.dealership.service.UserService;
import com.findmore.car.dealership.utils.Constants;
import com.findmore.car.dealership.utils.StringUtils;

/**
 * Useful methods for {@link Car}.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Component
public class CarComponent {
	private static final Pattern CAR_UUID_PATTERN = Pattern.compile("..-..-..");

	@Autowired
	private CarService carService;

	@Autowired
	private UserService userService;

	/**
	 * Returns all existing cars in system.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<CarForm> getAllCars() {
		List<CarForm> listCars = new ArrayList<>();
		for (Car car : this.carService.getAllCars()) {
			listCars.add(mergeToCarForm(car));
		}
		return listCars;
	}

	/**
	 * Check if a car form is valid or not.
	 * 
	 * @throws ComponentException if the object is not valid.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void validateCar(CarForm car, boolean isNew) throws ComponentException {
		if (car == null) {
			throw new ComponentException("Car object must not be null");
		}
		final ComponentException errors = new ComponentException("There are invalid fields of Car object");

		try {
			if (StringUtils.isEmpty(car.getUuid())) {
				errors.addError("UUID must not be empty");
			} else if (isNew && this.carService.getCar(car.getUuid().trim()) != null) {
				errors.addError("UUID " + car.getUuid() + " already exists");
			} else {
				final Matcher m = CAR_UUID_PATTERN.matcher(car.getUuid());
				if (!m.find()) {
					errors.addError("UUID must be in format XX-XX-XX");
				}
			}
		} catch (ServiceException e) {
			errors.addError("Error on check UUID: " + e.getMessage());
		}

		if (StringUtils.isEmpty(car.getBrand())) {
			errors.addError("Brand must not be empty");
		}

		if (StringUtils.isEmpty(car.getModel())) {
			errors.addError("Model must not be empty");
		}

		if (StringUtils.isEmpty(car.getFuel())) {
			errors.addError("Fuel must not be empty");
		} else {
			final FuelEnum fuel = FuelEnum.findByValue(car.getFuel());
			if (fuel == null) {
				errors.addError("Fuel selected not valid");
			}
		}

		try {
			if (isNew) {
				throw new ServiceException(""); // To set user and assigned null
			} else {
				if (car.getId() == null) {
					errors.addError("ID is not valid");
				} else if (this.carService.getCar(car.getId()) == null) {
					errors.addError("ID is not found");
				}
				if (car.getUserId() != null && userService.getUser(car.getUserId()) == null) {
					errors.addError("User selected not exists");
				}
			}
		} catch (ServiceException e) {
			car.setId(null);
			car.setUserId(null);
			car.setAssignedAt(null);
		}

		if (!errors.getErrors().isEmpty()) {
			throw errors;
		}
	}

	/**
	 * Add a new car to the system.
	 * 
	 * @throws ComponentException if could not save.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void addCar(CarForm carForm) throws ComponentException {
		try {
			final Car car = mergeToCar(carForm);
			this.carService.saveCar(car);
		} catch (ServiceException e) {
			throw new ComponentException("Error on save object Car: " + e.getMessage());
		}
	}

	/**
	 * Update an already existing car.
	 * 
	 * @throws ComponentException if could not save.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void updateCar(CarForm carForm) throws ComponentException {
		try {
			Car car = mergeToCar(carForm);
			this.carService.saveCar(car);
		} catch (ServiceException e) {
			throw new ComponentException("Error on save object Car: " + e.getMessage());
		}
	}

	/**
	 * Try to find a car by UUID.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public CarForm getCar(String uuid) {
		CarForm carForm = null;
		if (!StringUtils.isEmpty(uuid)) {
			try {
				carForm = mergeToCarForm(this.carService.getCar(uuid));
			} catch (ServiceException e) {
				e.printStackTrace();
			}
		}
		return carForm;
	}

	/**
	 * This method will search for a specific words in all fields from a
	 * {@link Car}.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<CarForm> fullSearchCars(String q) {
		List<CarForm> carsForm = new ArrayList<>();
		try {
			List<Car> cars = this.carService.fullSearchCars(q);
			if (cars != null) {
				for (Car car : cars) {
					carsForm.add(mergeToCarForm(car));
				}
			}
		} catch (ServiceException e) {
			e.printStackTrace();
		}

		return carsForm;
	}

	/**
	 * As the name shows this method will transform a {@link CarForm} to a
	 * {@link Car} object.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	private Car mergeToCar(CarForm carForm) throws ServiceException {
		Car car = null;
		if (carForm != null) {
			if (carForm.getId() != null) {
				car = this.carService.getCar(carForm.getId());
			}

			if (car == null) {
				car = new Car();
			}

			car.setBrand(carForm.getBrand());
			car.setModel(carForm.getModel());
			car.setUuid(carForm.getUuid());
			car.setFuel(carForm.getFuel());

			try {
				if (carForm.getUserId() != null) {
					final User newUser = userService.getUser(carForm.getUserId());
					if (newUser != null) {
						final Integer oldUserId = car.getUser() != null ? car.getUser().getId() : null;
						if (oldUserId == null || !oldUserId.equals(carForm.getUserId())) {
							car.setAssignedAt(new Date());
						}
						car.setUser(newUser);
						car.setOwners(car.getOwners() + 1);
					}
				} else {
					car.setUser(null);
					car.setAssignedAt(null);
				}
			} catch (ServiceException e) {
			}
		}

		return car;
	}

	/**
	 * As the name shows this method will transform a {@link Car} to a
	 * {@link CarForm} object.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	private static CarForm mergeToCarForm(Car car) {
		CarForm carForm = null;
		if (car != null) {
			carForm = new CarForm();
			carForm.setId(car.getId());
			carForm.setUuid(car.getUuid());
			carForm.setBrand(car.getBrand());
			carForm.setModel(car.getModel());
			carForm.setOwners(car.getOwners());
			carForm.setFuel(car.getFuel());
			if (car.getAssignedAt() != null) {
				carForm.setAssignedAt(Constants.SDF_DATETIME.format(car.getAssignedAt()));
			}
			if (car.getUser() != null) {
				carForm.setUserId(car.getUser().getId());
			}
		}
		return carForm;
	}

}
