
package org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class SaveEmployee2 {

    public static void main(String[] args) {

        Configuration conf = new Configuration();
        conf.configure();

        SessionFactory sf = conf.buildSessionFactory();
        Session ses = sf.openSession();

        Transaction tran = ses.beginTransaction();

        Employee2 e1 = new Employee2();
        e1.setName("Arpitha");
        e1.setPhno(9876543210L);
        e1.setEmail("arpitha@gmail.com");
        e1.setDesignation("Java Developer");
        e1.setSalary(250000);
        e1.setPassword("arp123");
        ses.save(e1);

        Employee2 e2 = new Employee2();
        e2.setName("Rithika");
        e2.setPhno(9876543211L);
        e2.setEmail("rithika@gmail.com");
        e2.setDesignation("Software Engineer");
        e2.setSalary(220000);
        e2.setPassword("rit123");
        ses.save(e2);

        Employee2 e3 = new Employee2();
        e3.setName("Sairam");
        e3.setPhno(9876543212L);
        e3.setEmail("sairam@gmail.com");
        e3.setDesignation("Backend Developer");
        e3.setSalary(240000);
        e3.setPassword("sai123");
        ses.save(e3);

        Employee2 e4 = new Employee2();
        e4.setName("Likhith");
        e4.setPhno(9876543213L);
        e4.setEmail("likhith@gmail.com");
        e4.setDesignation("Full Stack Developer");
        e4.setSalary(230000);
        e4.setPassword("lik123");
        ses.save(e4);

        Employee2 e5 = new Employee2();
        e5.setName("Apeksha");
        e5.setPhno(9876543214L);
        e5.setEmail("apeksha@gmail.com");
        e5.setDesignation("QA Engineer");
        e5.setSalary(210000);
        e5.setPassword("ape123");
        ses.save(e5);

        Employee2 e6 = new Employee2();
        e6.setName("Abhinav");
        e6.setPhno(9876543215L);
        e6.setEmail("abhinav@gmail.com");
        e6.setDesignation("DevOps Engineer");
        e6.setSalary(260000);
        e6.setPassword("abh123");
        ses.save(e6);

        Employee2 e7 = new Employee2();
        e7.setName("Harshitha");
        e7.setPhno(9876543216L);
        e7.setEmail("harshitha@gmail.com");
        e7.setDesignation("Data Analyst");
        e7.setSalary(225000);
        e7.setPassword("har123");
        ses.save(e7);

        Employee2 e8 = new Employee2();
        e8.setName("Varshitha");
        e8.setPhno(9876543217L);
        e8.setEmail("varshitha@gmail.com");
        e8.setDesignation("UI/UX Designer");
        e8.setSalary(215000);
        e8.setPassword("var123");
        ses.save(e8);

        Employee2 e9 = new Employee2();
        e9.setName("Kabsha");
        e9.setPhno(9876543218L);
        e9.setEmail("kabsha@gmail.com");
        e9.setDesignation("Project Manager");
        e9.setSalary(300000);
        e9.setPassword("kab123");
        ses.save(e9);
        
        Employee2 e10 = new Employee2();
        e9.setName("Anshman");
        e9.setPhno(9873473218L);
        e9.setEmail("ansh@gmail.com");
        e9.setDesignation("Manager");
        e9.setSalary(400000);
        e9.setPassword("ansh123");
        ses.save(e10);

        tran.commit();

        System.out.println("9 Employee Records Saved Successfully!");

        ses.close();
        sf.close();
    }
}