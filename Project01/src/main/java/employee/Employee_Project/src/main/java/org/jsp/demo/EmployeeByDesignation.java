package employee.Employee_Project.src.main.java.org.jsp.demo;


import java.util.List;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;
import org.hibernate.query.Query;

public class EmployeeByDesignation {
	
	public static void main(String[] args) {	
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef=conf.buildSessionFactory();
		Session ses= sef.openSession();
		
		Query<Employee>q=ses.createQuery("select e from Employee e where e.designation=?1");
		q.setParameter(1, "Developer");
		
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
