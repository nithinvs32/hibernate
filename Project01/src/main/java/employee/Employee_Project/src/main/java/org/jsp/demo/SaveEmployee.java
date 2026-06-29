package employee.Employee_Project.src.main.java.org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SaveEmployee {
	public static void main(String[] args) {
		Configuration conf = new Configuration();
		conf.configure();
		SessionFactory sef= conf.buildSessionFactory();
		Session ses= sef.openSession();
		Transaction tran = ses.getTransaction();
		tran.begin();
		
		Employee e = new Employee();
		e.setName("Riya");
		e.setPhone("9876543789");
		e.setPassword("Riya@123");
		e.setEmail("riya19@gmail.com");
		e.setDesignation("Developer");
		e.setSalary(120000);
		ses.save(e);
	
		
		
		Employee e1 = new Employee();
		e1.setName("Rajesh");
		e1.setPhone("8576544189");
		e1.setPassword("Rajesh@123");
		e1.setEmail("Rajesh34@gmail.com");
		e1.setDesignation("Senior-Developer");
		e1.setSalary(150000);
		ses.save(e1);
		
		Employee e2 = new Employee();
		e2.setName("Yeash");
		e2.setPhone("8776543789");
		e2.setPassword("Yeash@123");
		e2.setEmail("Yeash43@gmail.com");
		e2.setDesignation("Developer");
		e2.setSalary(190000);
		ses.save(e2);
		
		Employee e3 = new Employee();
		e3.setName("Pavan");
		e3.setPhone("9855543789");
		e3.setPassword("Pavan@123");
		e3.setEmail("pavan@gmail.com");
		e3.setDesignation("Manager");
		e3.setSalary(250000);
		ses.save(e3);
		
		Employee e4 = new Employee();
		e4.setName("Ramna");
		e4.setPhone("9877655442");
		e4.setPassword("Ramna@123");
		e4.setEmail("Ramna56@gmail.com");
		e4.setDesignation("HR");
		e4.setSalary(300000);
		ses.save(e4);
		
		tran.commit();
	}

}
