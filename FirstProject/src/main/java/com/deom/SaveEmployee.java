package com.deom;

import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.Transaction;

import org.hibernate.cfg.Configuration;

public class SaveEmployee {

	public static void main(String[] args) {
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		Transaction tran = ses.getTransaction();
		tran.begin();

		Employee e = new Employee();

		e.setName("Niranjan");

		e.setSal(145000);

		ses.save(e);

		Employee e1 = new Employee();

		e1.setName("Sourabh");

		e1.setSal(180000);

		ses.save(e1);

		tran.commit();

	}

}