package com.findmore.car.dealership.exception;

import javax.servlet.http.HttpServletRequest;

import org.springframework.web.bind.annotation.ControllerAdvice;
import org.springframework.web.servlet.ModelAndView;

/**
 * This Handler is responsible to parse all occurred exceptions before spring
 * sent them to front-end.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
@ControllerAdvice
public class ExceptionHandler {

	@org.springframework.web.bind.annotation.ExceptionHandler(Exception.class)
	public ModelAndView handleError(HttpServletRequest req, Exception ex) {
		final ModelAndView mav = new ModelAndView();

		// Beautify ComponentException to a HTML text.
		StringBuilder sb;
		if (ex instanceof ComponentException) {
			ComponentException ce = (ComponentException) ex;
			sb = new StringBuilder(ce.getSuperMessage());
			sb.append("<br/>");
			for (String e : ce.getErrors()) {
				sb.append("- ").append(e).append("<br/>");
			}
		} else {
			sb = new StringBuilder(ex.getMessage());
		}
		mav.addObject("exception", sb.toString());
		mav.addObject("url", req.getRequestURL());
		mav.setViewName("error");
		return mav;
	}

}
