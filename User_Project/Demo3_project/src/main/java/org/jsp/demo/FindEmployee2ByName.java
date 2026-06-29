package org.jsp.demo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FindEmployee2ByName {

	public static void main(String[] args) {

		Scanner sc = new Scanner(System.in);

		Configuration conf = new Configuration();
		conf.configure();

		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();

		System.out.println("Enter Employee Name:");
		String name = sc.next();

		Query<Employee2> q = ses.createQuery("select e from Employee2 e where e.name=?1");

		q.setParameter(1, name);

		List<Employee2> elist = q.getResultList();

		if (elist.size() > 0) {

			for (Employee2 emp : elist) {
				System.out.println("ID : " + emp.getId());
				System.out.println("Name : " + emp.getName());
				System.out.println("Phone : " + emp.getPhno());
				System.out.println("Email : " + emp.getEmail());
				System.out.println("Designation : " + emp.getDesignation());
				System.out.println("Salary : " + emp.getSalary());
				System.out.println("---------------------------");
			}

		} else {
			System.out.println("No Record Found");
		}

		ses.close();
		sef.close();
		sc.close();
	}
}
