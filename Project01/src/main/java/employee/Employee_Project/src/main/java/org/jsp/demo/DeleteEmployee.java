package employee.Employee_Project.src.main.java.org.jsp.demo;

import java.util.Scanner;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteEmployee {
	public static void main(String[] args) {
		Scanner sc = new Scanner(System.in);
		System.out.println("Enter Employee id ");
		int eid = sc.nextInt();
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef = conf.buildSessionFactory();
		Session ses = sef.openSession();
		Transaction tran = ses.getTransaction();
		tran.begin();
		Employee e1 = ses.get(Employee.class, eid);
		if (e1 != null) {
			ses.delete(e1);
			tran.commit();

		} else {
			System.err.println("Element not found");
		}

	}

}
