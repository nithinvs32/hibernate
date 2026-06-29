package com.deom;

//import javax.persistence.Persistence;

import org.hibernate.Session;

import org.hibernate.SessionFactory;

import org.hibernate.cfg.Configuration;

public class FetchEmployeeByGet {

	public static void main(String[] args) {

		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
//Employee el-ses.get(Employee.class, 1);
//
//System.out.println(el.getId());//NullPointerException

		Employee e2 = ses.get(Employee.class, 2);

		System.out.println(e2.getId());

		System.out.println(e2.getName());
		
	}
}