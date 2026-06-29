package oneToMany;

import javax.persistence.*;
import java.util.List;

public class DeptEmpDAO {

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("myunit");

    // 1. Find Department by ID - using em.find()
    public Department findDeptById(int id) {
        EntityManager em = emf.createEntityManager();
        Department d = em.find(Department.class, id);
        em.close();
        System.out.println("1. Find Dept by ID: " + d);
        return d;
    }

    // 2. Find Department by Name (dname)
    public List<Department> findDeptByName(String dname) {
        EntityManager em = emf.createEntityManager();
        List<Department> list = em.createQuery(
                "SELECT d FROM Department d WHERE d.dname = :dname",
                Department.class)
                .setParameter("dname", dname)
                .getResultList();
        em.close();
        System.out.println("2. Find Dept by Name: " + list);
        return list;
    }

    // 3. Find Department by Location
    public List<Department> findDeptByLocation(String location) {
        EntityManager em = emf.createEntityManager();
        List<Department> list = em.createQuery(
                "SELECT d FROM Department d WHERE d.location = :location",
                Department.class)
                .setParameter("location", location)
                .getResultList();
        em.close();
        System.out.println("3. Find Dept by Location: " + list);
        return list;
    }

    // 4. Find Employee by ID - using em.find()
    public Employee findEmpById(int id) {
        EntityManager em = emf.createEntityManager();
        Employee e = em.find(Employee.class, id);
        em.close();
        System.out.println("4. Find Employee by ID: " + e);
        return e;
    }

    // 5. Find Employees by Name
    public List<Employee> findEmpByName(String name) {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery(
                "SELECT e FROM Employee e WHERE e.name = :name",
                Employee.class)
                .setParameter("name", name)
                .getResultList();
        em.close();
        System.out.println("5. Find Employees by Name: " + list);
        return list;
    }

    // 6. Find Employees by Salary
    public List<Employee> findEmpBySalary(double salary) {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery(
                "SELECT e FROM Employee e WHERE e.salary = :salary",
                Employee.class)
                .setParameter("salary", salary)
                .getResultList();
        em.close();
        System.out.println("6. Find Employees by Salary: " + list);
        return list;
    }

    // 7. Find Employees by Department ID (via join table)
    public List<Employee> findEmpByDeptId(int deptno) {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery(
                "SELECT e FROM Department d JOIN d.emps e WHERE d.deptno = :deptno",
                Employee.class)
                .setParameter("deptno", deptno)
                .getResultList();
        em.close();
        System.out.println("7. Find Employees by Dept ID: " + list);
        return list;
    }

    // 8. Find Employees by Dept ID and Name
    public List<Employee> findEmpByDeptIdAndName(int deptno, String dname) {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery(
                "SELECT e FROM Department d JOIN d.emps e " +
                "WHERE d.deptno = :deptno AND d.dname = :dname",
                Employee.class)
                .setParameter("deptno", deptno)
                .setParameter("dname", dname)
                .getResultList();
        em.close();
        System.out.println("8. Find Employees by Dept ID+Name: " + list);
        return list;
    }

    // 9. Find Employees by Dept ID and Location
    public List<Employee> findEmpByDeptIdAndLocation(int deptno, String location) {
        EntityManager em = emf.createEntityManager();
        List<Employee> list = em.createQuery(
                "SELECT e FROM Department d JOIN d.emps e " +
                "WHERE d.deptno = :deptno AND d.location = :location",
                Employee.class)
                .setParameter("deptno", deptno)
                .setParameter("location", location)
                .getResultList();
        em.close();
        System.out.println("9. Find Employees by Dept ID+Location: " + list);
        return list;
    }

    // 10. Find Department by Employee ID (via join table)
    public Department findDeptByEmpId(int empId) {
        EntityManager em = emf.createEntityManager();
        Department d = em.createQuery(
                "SELECT d FROM Department d JOIN d.emps e WHERE e.id = :empId",
                Department.class)
                .setParameter("empId", empId)
                .getSingleResult();
        em.close();
        System.out.println("10. Find Dept by Emp ID: " + d);
        return d;
    }

    // Save Department (cascades to Employees automatically)
    public void saveDept(Department dept) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(dept);
        em.getTransaction().commit();
        em.close();
        System.out.println("Saved: " + dept);
    }
}