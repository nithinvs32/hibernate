package org.jsp.demo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FindEmployee2ByDesignation {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();

		System.out.println("Enter Designation:");
		String designation = sc.nextLine();

		Query<Employee2> q = ses.createQuery("select e from Employee2 e where e.designation=?1");

		q.setParameter(1, designation);

		List<Employee2> elist = q.getResultList();

		if (elist.size() > 0) {

			for (Employee2 emp : elist) {
				System.out.println(emp);
			}

		} else {
			System.err.println("No Record Found");
		}

		ses.close();
		sef.close();
		sc.close();
	}
}
