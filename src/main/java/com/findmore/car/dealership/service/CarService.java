package com.findmore.car.dealership.service;

import java.util.ArrayList;
import java.util.List;

import javax.transaction.Transactional;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.findmore.car.dealership.exception.ServiceException;
import com.findmore.car.dealership.model.Car;
import com.findmore.car.dealership.repo.CarRepository;

/**
 * Implementation of {@link Car} service.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Service
@Transactional
public class CarService {

	@Autowired
	private CarRepository carRepo;

	/**
	 * Save car.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void saveCar(Car car) throws ServiceException {
		if (car == null) {
			throw new ServiceException("Car must not be null");
		} else if (car.getId() == null) {
			carRepo.save(car);
		} else if (car.getId() != null) {
			final Car carDb = carRepo.findById(car.getId(), Car.class);
			if (carDb == null) {
				throw new ServiceException("Car " + car.getId() + " not found");
			} else {
				carRepo.update(car);
			}
		}
	}

	/**
	 * Delete car.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public void deleteCar(Integer id) throws ServiceException {
		final Car c = getCar(id);
		if (c == null) {
			throw new ServiceException("Car " + id + " not found");
		} else if (c.getUser() != null) {
			throw new ServiceException("Car " + id + " has an user assigned");
		} else {
			this.carRepo.delete(id, Car.class);
		}
	}

	/**
	 * Find car by ID.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public Car getCar(Integer id) throws ServiceException {
		if (id == null) {
			throw new ServiceException("User ID must not be null");
		}
		return this.carRepo.findById(id, Car.class);
	}

	/**
	 * Returns all existing cars.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<Car> getAllCars() {
		return new ArrayList<>(this.carRepo.findAll(Car.class));
	}

	/**
	 * Get car by UUID.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public Car getCar(String uuid) throws ServiceException {
		Car c = null;
		if (uuid != null) {
			c = this.carRepo.findByUuid(uuid);
		}
		return c;
	}

	/**
	 * Search cars.
	 * 
	 * @author hyordanov
	 * @since 2019-11-11
	 * 
	 */
	public List<Car> fullSearchCars(String q) throws ServiceException {
		List<Car> c = null;
		if (q != null) {
			c = this.carRepo.fullSearch(q.replace("%", ""));
		}
		return c;
	}
}
