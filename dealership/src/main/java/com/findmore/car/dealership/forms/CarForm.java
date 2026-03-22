package com.findmore.car.dealership.forms;

import java.io.Serializable;

import com.findmore.car.dealership.model.Car;

/**
 * A simple and serializable class of {@link Car}. Usually responsible to send
 * to front-end.
 * 
 * @author hyordanov
 * @since 2019-11-11
 * 
 */
public class CarForm implements Serializable {
	private static final long serialVersionUID = 1L;
	private Integer id;
	private String brand;
	private String uuid;
	private String model;
	private String fuel;
	private Integer owners = 0;
	private String assignedAt;
	private Integer userId;

	public CarForm() {
	}

	public Integer getId() {
		return id;
	}

	public void setId(Integer id) {
		this.id = id;
	}

	public String getBrand() {
		return brand;
	}

	public void setBrand(String brand) {
		this.brand = brand;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	public String getModel() {
		return model;
	}

	public void setModel(String model) {
		this.model = model;
	}

	public String getFuel() {
		return fuel;
	}

	public void setFuel(String fuel) {
		this.fuel = fuel;
	}

	public Integer getOwners() {
		return owners;
	}

	public void setOwners(Integer owners) {
		this.owners = owners;
	}

	public String getAssignedAt() {
		return assignedAt;
	}

	public void setAssignedAt(String assignedAt) {
		this.assignedAt = assignedAt;
	}

	public Integer getUserId() {
		return userId;
	}

	public void setUserId(Integer userId) {
		this.userId = userId;
	}
}
