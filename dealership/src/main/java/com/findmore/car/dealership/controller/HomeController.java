package com.findmore.car.dealership.controller;

import java.util.Date;

import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ResponseBody;
import org.springframework.web.servlet.ModelAndView;

import com.findmore.car.dealership.utils.Constants;

/**
 * All endpoint features for home.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@Controller
public class HomeController {

	@GetMapping("favicon.ico")
	@ResponseBody
	public void noFavicon() {
	}

	@GetMapping(value = "/")
	public ModelAndView home() throws Exception {
		final Date instant = new Date();
		final ModelAndView view = new ModelAndView("home");
		view.addObject("date", Constants.SDF_DATE.format(instant));
		view.addObject("time", Constants.SDF_TIME.format(instant));
		return view;
	}
}
