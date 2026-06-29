package employee.Employee_Project.src.main.java.org.jsp.demo;

import java.util.List;
import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class FetchUsingPhoneAndPassword {

		public static void main(String[] args) {
			Scanner sc = new Scanner(System.in);
			System.out.println("Enter Employee Phoneno ");
			String ephone=sc.next();
			System.out.println("Enter Employee Password ");
			String epas =sc.next();
			
			Configuration conf = new Configuration();
			conf.configure();
			SessionFactory sef=conf.buildSessionFactory();
			Session ses= sef.openSession();
			
			Query<Employee>q=ses.createQuery("Select e from Employee e where e.phone=?1 AND e.password = ?2");
			q.setParameter(1, ephone);
			q.setParameter(2, epas);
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

