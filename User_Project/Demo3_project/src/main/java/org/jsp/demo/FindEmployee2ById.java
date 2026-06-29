package org.jsp.demo;

import java.util.Scanner;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.cfg.Configuration;

public class FindEmployee2ById {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Configuration conf = new Configuration();
        conf.configure();

        SessionFactory sf = conf.buildSessionFactory();
        Session ses = sf.openSession();

        System.out.println("Enter Employee ID:");
        int id = sc.nextInt();

        Employee2 e = ses.get(Employee2.class, id);

        if (e != null) {
            System.out.println("ID : " + e.getId());
            System.out.println("Name : " + e.getName());
            System.out.println("Phone : " + e.getPhno());
            System.out.println("Email : " + e.getEmail());
            System.out.println("Designation : " + e.getDesignation());
            System.out.println("Salary : " + e.getSalary());
        } else {
            System.out.println("Employee Not Found");
        }

        ses.close();
        sf.close();
        sc.close();
    }
}