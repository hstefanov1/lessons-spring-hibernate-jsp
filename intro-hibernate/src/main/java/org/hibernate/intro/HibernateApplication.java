package org.hibernate.intro;

import java.util.Date;
import java.util.List;

import org.hibernate.intro.model.Car;
import org.hibernate.intro.model.User;
import org.hibernate.intro.service.HibernateService;

public class HibernateApplication {

	public static void main(String[] args) throws Exception {
		final HibernateService db = HibernateService.getInstance();

		// Save car and user (in same transaction)
		db.execute((session) -> {
			final User u = new User();
			u.setLicense("My-License-Code");
			u.setName("First and Second name");
			session.persist(u);

			final Car c = new Car();
			c.setBrand("Brand");
			c.setFuel("fuel");
			c.setModel("model");
			c.setUuid("uuid");
			c.setUser(u);
			c.setOwners(1);
			c.setAssignedAt(new Date());
			session.persist(c);

			return null;
		});

		// Get user and car (in different transactions)
		final User u = db.execute((session) -> {
			final List<?> list = session.createQuery("select u from User as u").getResultList();
			return (User) list.get(0);
		});

		final Car c = db.execute((session) -> {
			final List<?> list = session.createQuery("select c from Car as c").getResultList();
			return (Car) list.get(0);
		});

		System.out.println();
		System.out.println("************** DATA **************");
		System.out.println(u.toString());
		System.out.println(c.toString());
		System.out.println("************ FINISHED ************");
	}
}

