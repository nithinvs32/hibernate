package org.jsp.demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FindUserById {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();

		System.out.println("Enter User ID:");
		int id = sc.nextInt();

		User u = ses.get(User.class, id);

		if (u != null) {
			System.out.println("User Found");
			System.out.println("ID : " + u.getId());
			System.out.println("Name : " + u.getName());
			System.out.println("Phone Number : " + u.getPhno());
			System.out.println("Email : " + u.getEmail());
			System.out.println("Password : " + u.getPassword());
		} else {
			System.out.println("User Not Found");
		}

		ses.close();
		sf.close();
		sc.close();
	}
}
