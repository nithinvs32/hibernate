package org.jsp.demo;

import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.hibernate.Transaction;
import org.hibernate.cfg.Configuration;

public class DeleteEmployee2 {

    public static void main(String[] args) {

        Configuration conf = new Configuration();
        conf.configure();

        SessionFactory sf = conf.buildSessionFactory();
        Session ses = sf.openSession();

        Transaction trans = ses.beginTransaction();

        Employee2 e = ses.get(Employee2.class, 7);

        if (e != null) {
            ses.delete(e);
            trans.commit();
            System.out.println("Record Deleted Successfully");
        } else {
            System.out.println("Employee Not Found");
        }

        ses.close();
        sf.close();
    }
}
