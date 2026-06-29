package employee.Employee_Project.src.main.java.org.jsp.demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FetchEmployeeById {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee id ");
		int eid=sc.nextInt();
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses= sef.openSession();
		Employee e=ses.load(Employee.class,eid);
		System.out.println(e.getId());
		System.out.println(e.getName());
	}

}
