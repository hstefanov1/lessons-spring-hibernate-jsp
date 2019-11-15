package org.hibernate.intro.service;

import java.io.File;
import java.net.URL;
import java.util.function.Function;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;
import org.hibernate.intro.model.Car;
import org.hibernate.intro.model.User;

public final class HibernateService {
	private static HibernateService instance;

	private SessionFactory factory;

	public static HibernateService getInstance() throws Exception {
		if (instance == null) {
			instance = new HibernateService();
		}
		return instance;
	}

	private HibernateService() throws Exception {
		try {
			final ClassLoader cl = getClass().getClassLoader();
			final URL url = cl.getResource("hibernate.cfg.xml");
			final File hibConf = new File(url.getFile());
			this.factory = new Configuration().configure(hibConf).addAnnotatedClass(User.class)
					.addAnnotatedClass(Car.class).buildSessionFactory();
		} catch (Exception ex) {
			throw new Exception("Could not init Database Executor", ex);
		}
	}

	public <R> R execute(Function<Session, R> function) throws Exception {
		Session session = null;
		Transaction tx = null;
		R result = null;
		try {
			session = this.factory.openSession();
			tx = session.beginTransaction();
			result = function.apply(session);

			tx.commit();
		} catch (Exception e) {
			if (tx != null) {
				tx.rollback();
			}
			throw new Exception("Could not execute database operation", e);
		} finally {
			session.close();
		}

		return result;
	}

}
