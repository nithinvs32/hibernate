package org.jsp.demo;

import java.util.List;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FetchPhnoOfAllUser {

	public static void main(String[] args) {

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sf = conf.buildSessionFactory();
		Session ses = sf.openSession();

		Query<Long> q = ses.createQuery("select u.phno from User u");

		List<Long> plist = q.getResultList();

		if (plist.size() > 0) {

			System.out.println("Phone Numbers of All Users:");

			for (Long phno : plist) {
				System.out.println(phno);
			}

		} else {
			System.out.println("No Records Found");
		}

		ses.close();
		sf.close();
	}
}