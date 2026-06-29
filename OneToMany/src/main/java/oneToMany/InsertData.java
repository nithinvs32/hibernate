package oneToMany;

import javax.persistence.*;
import java.util.Arrays;

public class InsertData {
    public static void main(String[] args) {

        EntityManagerFactory emf =
                Persistence.createEntityManagerFactory("myunit");
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();

        // Department 1 - IT
        Employee e1 = new Employee();
        e1.setName("Ravi Kumar");
        e1.setSalary(55000);

        Employee e2 = new Employee();
        e2.setName("Priya Singh");
        e2.setSalary(75000);

        Employee e3 = new Employee();
        e3.setName("Arjun Mehta");
        e3.setSalary(45000);

        Department d1 = new Department();
        d1.setDname("IT");
        d1.setLocation("Bangalore");
        d1.setEmps(Arrays.asList(e1, e2, e3));

        // Department 2 - HR
        Employee e4 = new Employee();
        e4.setName("Sneha Rao");
        e4.setSalary(50000);

        Employee e5 = new Employee();
        e5.setName("Kiran Naik");
        e5.setSalary(80000);

        Department d2 = new Department();
        d2.setDname("HR");
        d2.setLocation("Mumbai");
        d2.setEmps(Arrays.asList(e4, e5));

        // Department 3 - Finance
        Employee e6 = new Employee();
        e6.setName("Amit Shah");
        e6.setSalary(90000);

        Department d3 = new Department();
        d3.setDname("Finance");
        d3.setLocation("Delhi");
        d3.setEmps(Arrays.asList(e6));

        em.persist(d1);  // cascade saves e1, e2, e3
        em.persist(d2);  // cascade saves e4, e5
        em.persist(d3);  // cascade saves e6

        em.getTransaction().commit();
        em.close();
        emf.close();

        System.out.println("Data inserted successfully!");
        System.out.println("3 tables created: DEPARTMENT, EMPLOYEE, DEPARTMENT_EMPS");
    }
}