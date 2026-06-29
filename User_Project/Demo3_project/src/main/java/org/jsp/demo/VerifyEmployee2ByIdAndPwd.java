package org.jsp.demo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class VerifyEmployee2ByIdAndPwd {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();

		System.out.println("Enter Employee Id:");
		int id = sc.nextInt();

		System.out.println("Enter Password:");
		String pwd = sc.next();

		Query<Employee2> q = ses.createQuery("select e from Employee2 e where e.id=?1 and e.password=?2");

		q.setParameter(1, id);
		q.setParameter(2, pwd);

		List<Employee2> elist = q.getResultList();

		if (elist.size() > 0) {
			System.out.println("Valid Employee");

			for (Employee2 emp : elist) {
				System.out.println(emp);
			}
		} else {
			System.out.println("Invalid Employee");
		}

		ses.close();
		sef.close();
		sc.close();
	}
}
