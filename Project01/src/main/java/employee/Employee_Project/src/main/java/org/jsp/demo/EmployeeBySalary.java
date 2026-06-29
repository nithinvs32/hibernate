package employee.Employee_Project.src.main.java.org.jsp.demo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class EmployeeBySalary {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee ESalary ");
		double esal=sc.nextDouble();
		
		
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses= sef.openSession();
		
		Query<Employee>q=ses.createQuery("select e from Employee e where e.salary=?1");
		q.setParameter(1, esal);
		
		List<Employee> elist = q.getResultList();
		if(elist.size()>0) {
			for(Employee emp: elist) {
				System.out.println(emp);
			}
			
		}
		else {
			System.err.println("Element not found");
		}
	}

}
