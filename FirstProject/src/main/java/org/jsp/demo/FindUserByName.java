package org.jsp.demo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FindUserByName {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();

		System.out.println("Enter User Name:");
		String name = sc.nextLine();

		Query<User> q = ses.createQuery("select u from User u where u.name=?1");

		q.setParameter(1, name);

		List<User> ulist = q.getResultList();

		if (ulist.size() > 0) {

			for (User u : ulist) {
				System.out.println("ID : " + u.getId());
				System.out.println("Name : " + u.getName());
				System.out.println("Phone Number : " + u.getPhno());
				System.out.println("Email : " + u.getEmail());
				System.out.println("Password : " + u.getPassword());
				System.out.println("--------------------------");
			}

		} else {
			System.out.println("No User Found");
		}

		ses.close();
		sf.close();
		sc.close();
	}
}
