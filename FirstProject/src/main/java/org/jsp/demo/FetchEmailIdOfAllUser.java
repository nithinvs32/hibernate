package org.jsp.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FetchEmailIdOfAllUser {

	public static void main(String[] args) {

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();

		Query<String> q = ses.createQuery("select u.email from User u");

		List<String> elist = q.getResultList();

		if (elist.size() > 0) {

			System.out.println("Email IDs of All Users:");

			for (String email : elist) {
				System.out.println(email);
			}

		} else {
			System.out.println("No Records Found");
		}

		ses.close();
		sf.close();
	}
}