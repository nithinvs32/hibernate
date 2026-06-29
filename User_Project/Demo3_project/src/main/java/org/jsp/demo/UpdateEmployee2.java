package org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class UpdateEmployee2{

    public static void main(String[] args) {

        Configuration conf = new Configuration();
        conf.configure();

        SessionFactory sf = conf.buildSessionFactory();
        Session ses = sf.openSession();

        Transaction trans = ses.beginTransaction();

        // Update Employee with ID 1
        Employee2 e1 = new Employee2();
        e1.setId(1);
        e1.setName("Arpitha");
        e1.setPhno(9876543210L);
        e1.setEmail("arpitha@gmail.com");
        e1.setDesignation("Senior Java Developer");
        e1.setSalary(350000);
        e1.setPassword("arp123");

        ses.update(e1);

        // Update Employee with ID 2
        Employee2 e2 = new Employee2();
        e2.setId(2);
        e2.setName("Rithika");
        e2.setPhno(9876543211L);
        e2.setEmail("rithika@gmail.com");
        e2.setDesignation("Technical Lead");
        e2.setSalary(400000);
        e2.setPassword("rit123");

        ses.update(e2);

        trans.commit();

        System.out.println("Records Updated Successfully");

        ses.close();
        sf.close();
    }
}