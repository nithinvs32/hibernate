package org.jsp.demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateUser {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();

		System.out.println("Enter User ID to Update:");
		int id = sc.nextInt();
		sc.nextLine();

		User u = ses.get(User.class, id);

		if (u != null) {

			System.out.println("Enter New Name:");
			u.setName(sc.nextLine());

			System.out.println("Enter New Phone Number:");
			u.setPhno(sc.nextLong());
			sc.nextLine();

			System.out.println("Enter New Email:");
			u.setEmail(sc.nextLine());

			System.out.println("Enter New Password:");
			u.setPassword(sc.nextLine());

			Transaction trans = ses.beginTransaction();
			trans.commit();

			System.out.println("User Updated Successfully");

		} else {
			System.out.println("User Not Found");
		}

		ses.close();
		sf.close();
		sc.close();
	}
}
