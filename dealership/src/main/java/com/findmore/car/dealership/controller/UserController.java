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

import com.findmore.car.dealership.component.UserComponent;
import com.findmore.car.dealership.forms.UserForm;
import com.findmore.car.dealership.utils.StringUtils;

/**
 * All endpoint features for users.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Controller
@RequestMapping("/user")
public class UserController {

	@Autowired
	private UserComponent userComponent;

	@GetMapping(value = "/list")
	public ModelAndView list() throws Exception {
		final List<UserForm> users = this.userComponent.getAllUsers();
		final long usersWithoutCars = users.stream().parallel().filter(u -> u.getCarsCount() == 0).count();
		final long usersWithCars = users.stream().parallel().filter(u -> u.getCarsCount() > 0).count();

		final ModelAndView view = new ModelAndView("users");
		view.addObject("users", users);
		view.addObject("usersWithoutCars", usersWithoutCars);
		view.addObject("usersWithCars", usersWithCars);
		return view;
	}

	@GetMapping(value = "/get/{license}")
	@ResponseBody
	public UserForm getUser(@PathVariable String license) {
		return this.userComponent.getUser(license);
	}

	@PostMapping(value = "/search")
	public ModelAndView search(String q) throws Exception {
		List<UserForm> users = null;
		if (!StringUtils.isEmpty(q)) {
			users = this.userComponent.fullSearchCars(StringUtils.fixedSize(q, 50));
		} else {
			users = this.userComponent.getAllUsers();
		}

		final ModelAndView view = list();
		view.addObject("users", users);
		view.addObject("q", q);
		return view;
	}

	@PostMapping(value = "/add")
	public ModelAndView add(UserForm user) throws Exception {
		this.userComponent.validateUser(user, true);
		this.userComponent.addUser(user);
		return list();
	}

	@PostMapping(value = "/update")
	public ModelAndView update(UserForm user) throws Exception {
		this.userComponent.validateUser(user, false);
		this.userComponent.updateUser(user);
		return list();
	}
}
