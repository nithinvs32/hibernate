package org.jsp.demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SaveUser {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();

		Transaction trans = ses.beginTransaction();

		User u = new User();

		System.out.println("Enter Name:");
		u.setName(sc.nextLine());

		System.out.println("Enter Phone Number:");
		u.setPhno(sc.nextLong());

		sc.nextLine();

		System.out.println("Enter Email:");
		u.setEmail(sc.nextLine());

		System.out.println("Enter Password:");
		u.setPassword(sc.nextLine());

		ses.save(u);

		trans.commit();

		System.out.println("User Saved Successfully");

		ses.close();
		sf.close();
		sc.close();
	}
}
