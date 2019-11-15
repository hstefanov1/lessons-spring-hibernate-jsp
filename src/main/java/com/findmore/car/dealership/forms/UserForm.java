package com.findmore.car.dealership.forms;

import java.io.Serializable;

/**
 * A simple and serializable class of {@link UserForm}. Usually responsible to
 * send to front-end.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
public class UserForm implements Serializable {
	private static final long serialVersionUID = 1L;

	private Integer id;
	private String name;
	private String license;
	private Integer carsCount = 0;

	public UserForm() {
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getName() {
		return name;
	}

	public void setName(String name) {
		this.name = name;
	}

	public String getLicense() {
		return license;
	}

	public void setLicense(String license) {
		this.license = license;
	}

	public Integer getCarsCount() {
		return carsCount;
	}

	public void setCarsCount(Integer carsCount) {
		this.carsCount = carsCount;
	}

}
