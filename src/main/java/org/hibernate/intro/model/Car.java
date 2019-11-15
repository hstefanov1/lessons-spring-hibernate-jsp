package org.hibernate.intro.model;

import java.util.Date;

import javax.persistence.Column;
import javax.persistence.Entity;
import javax.persistence.FetchType;
import javax.persistence.GeneratedValue;
import javax.persistence.GenerationType;
import javax.persistence.Id;
import javax.persistence.JoinColumn;
import javax.persistence.OneToOne;
import javax.persistence.Table;
import javax.persistence.Temporal;
import javax.persistence.TemporalType;

/**
 * A simple POJO representing the database table for Cars.
 * 
 * @author hyordanov
 * @since 2019-11-12
 * 
 */
@Entity
@Table(name = "car")
public class Car {
	@Id
	@GeneratedValue(strategy = GenerationType.AUTO)
	@Column(name = "id", unique = true, nullable = false)
	private Integer id;

	@Column(name = "brand", nullable = false)
	private String brand;

	@Column(name = "uuid", nullable = false, unique = true)
	private String uuid;

	@Column(name = "model", nullable = false)
	private String model;

	@Column(name = "fuel", nullable = true)
	private String fuel;

	@Column(name = "owners", nullable = false)
	private Integer owners = 0;

	@Temporal(TemporalType.TIMESTAMP)
	@Column(name = "assignedAt")
	private Date assignedAt;

	@OneToOne(fetch = FetchType.LAZY)
	@JoinColumn(name = "user_id")
	private User user;

	public Car() {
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
		return owners != null ? owners : 0;
	}

	public void setOwners(Integer owners) {
		this.owners = owners;
	}

	public Date getAssignedAt() {
		return assignedAt;
	}

	public void setAssignedAt(Date assignedAt) {
		this.assignedAt = assignedAt;
	}

	public User getUser() {
		return user;
	}

	public void setUser(User user) {
		this.user = user;
	}

	public String getUuid() {
		return uuid;
	}

	public void setUuid(String uuid) {
		this.uuid = uuid;
	}

	@Override
	public String toString() {
		StringBuilder builder = new StringBuilder();
		builder.append("Car  [id=").append(id).append(", brand=").append(brand).append(", uuid=").append(uuid)
				.append(", model=").append(model).append(", fuel=").append(fuel).append(", owners=").append(owners)
				.append(", assignedAt=").append(assignedAt).append(", user=").append(user.getId()).append("]");
		return builder.toString();
	}

}
