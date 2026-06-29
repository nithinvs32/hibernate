package org.jsp.demo;
import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class VerifyUserByPhnoAndPwd {


		public static void main(String[] args) {

			Scanner sc = new Scanner(System.in);

			Configuration conf = new Configuration();
			conf.configure();

			SessionFactory sef = conf.buildSessionFactory();
			Session ses = sef.openSession();

			System.out.println("Enter Phone Number:");
			long phno = sc.nextLong();

			System.out.println("Enter Password:");
			String pwd = sc.next();

			Query<User> q = ses.createQuery("select u from User u where u.phno=?1 and u.password=?2");

			q.setParameter(1, phno);
			q.setParameter(2, pwd);

			List<User> elist = q.getResultList();

			if (elist.size() > 0) {
				System.out.println("Valid User");
			} else {
				System.out.println("Invalid User");
			}

			ses.close();
			sef.close();
			sc.close();
		}
}
