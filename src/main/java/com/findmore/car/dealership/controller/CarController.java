package com.findmore.car.dealership.controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.findmore.car.dealership.component.CarComponent;
import com.findmore.car.dealership.component.UserComponent;
import com.findmore.car.dealership.forms.CarForm;
import com.findmore.car.dealership.utils.StringUtils;

/**
 * All endpoint features for the cars.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Controller
@RequestMapping("/car")
public class CarController {

	@Autowired
	private CarComponent carComponent;

	@Autowired
	private UserComponent userComponent;

	@GetMapping(value = "/list")
	public ModelAndView list() throws Exception {
		final ModelAndView view = new ModelAndView("cars");
		final List<CarForm> cars = this.carComponent.getAllCars();
		final long carsWithoutOwners = cars.stream().parallel().filter(c -> c.getUserId() == null).count();
		final long carsWithOwners = cars.stream().parallel().filter(c -> c.getUserId() != null).count();

		view.addObject("cars", cars);
		view.addObject("carsWithoutOwners", carsWithoutOwners);
		view.addObject("carsWithOwners", carsWithOwners);
		view.addObject("users", this.userComponent.getAllUsers());
		return view;
	}

	@GetMapping(value = "/get/{uuid}")
	@ResponseBody
	public CarForm getCar(@PathVariable String uuid) {
		return this.carComponent.getCar(uuid);
	}

	@PostMapping(value = "/add")
	public ModelAndView add(CarForm car) throws Exception {
		this.carComponent.validateCar(car, true);
		this.carComponent.addCar(car);
		return list();
	}

	@PostMapping(value = "/update")
	public ModelAndView update(CarForm car) throws Exception {
		this.carComponent.validateCar(car, false);
		this.carComponent.updateCar(car);
		return list();
	}

	@PostMapping(value = "/search")
	public ModelAndView search(String q) throws Exception {
		List<CarForm> cars = null;
		if (!StringUtils.isEmpty(q)) {
			cars = this.carComponent.fullSearchCars(StringUtils.fixedSize(q, 50));
		} else {
			cars = this.carComponent.getAllCars();
		}

		final ModelAndView view = list();
		view.addObject("cars", cars);
		view.addObject("q", q);
		view.addObject("users", this.userComponent.getAllUsers());
		return view;
	}
}
