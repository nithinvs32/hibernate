package org.jsp.demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteUserById {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();

		System.out.println("Enter User ID to Delete:");
		int id = sc.nextInt();

		User u = ses.get(User.class, id);

		if (u != null) {

			Transaction trans = ses.beginTransaction();

			ses.delete(u);

			trans.commit();

			System.out.println("User Deleted Successfully");
		}
		else {
			System.out.println("User Not Found");
		}

		ses.close();
		sf.close();
		sc.close();
	}
}
