package org.jsp.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FetchAllUser {

	public static void main(String[] args) {

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();

		Query<User> q = ses.createQuery("select u from User u");

		List<User> ulist = q.getResultList();

		if (ulist.size() > 0) {

			for (User u : ulist) {
				System.out.println(u);
			}

		} else {
			System.out.println("No Records Found");
		}

		ses.close();
		sf.close();
	}
}