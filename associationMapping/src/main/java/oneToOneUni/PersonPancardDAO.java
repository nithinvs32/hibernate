package oneToOneUni;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

public class PersonPancardDAO {

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("myunit");

    // 1. Find Person by ID
    public Person findPersonById(int id) {
        EntityManager em = emf.createEntityManager();
        Person p = em.find(Person.class, id);
        em.close();
        System.out.println("1. Find Person by ID: " + p);
        return p;
    }

    // 2. Find Person by Name
    public List<Person> findPersonByName(String name) {
        EntityManager em = emf.createEntityManager();
        List<Person> list = em.createQuery(
                "SELECT p FROM Person p WHERE p.name = :name", Person.class)
                .setParameter("name", name)
                .getResultList();
        em.close();
        System.out.println("2. Find Person by Name: " + list);
        return list;
    }

    // 3. Find Person by Phone
    public Person findPersonByPhone(String phone) {
        EntityManager em = emf.createEntityManager();
        Person p = em.createQuery(
                "SELECT p FROM Person p WHERE p.phone = :phone", Person.class)
                .setParameter("phone", phone)
                .getSingleResult();
        em.close();
        System.out.println("3. Find Person by Phone: " + p);
        return p;
    }

    // 4. Find Pancard by ID
    public Pancard findPancardById(int id) {
        EntityManager em = emf.createEntityManager();
        Pancard pc = em.find(Pancard.class, id);
        em.close();
        System.out.println("4. Find Pancard by ID: " + pc);
        return pc;
    }

    // 5. Find Pancard by Number
    public Pancard findPancardByNumber(String number) {
        EntityManager em = emf.createEntityManager();
        Pancard pc = em.createQuery(
                "SELECT pc FROM Pancard pc WHERE pc.number = :number", Pancard.class)
                .setParameter("number", number)
                .getSingleResult();
        em.close();
        System.out.println("5. Find Pancard by Number: " + pc);
        return pc;
    }

    // 6. Find Pancard by Number and Date of Birth
    public Pancard findPancardByNumberAndDob(String number, LocalDate dob) {
        EntityManager em = emf.createEntityManager();
        Pancard pc = em.createQuery(
                "SELECT pc FROM Pancard pc WHERE pc.number = :number AND pc.dateOfBirth = :dob",
                Pancard.class)
                .setParameter("number", number)
                .setParameter("dob", dob)
                .getSingleResult();
        em.close();
        System.out.println("6. Find Pancard by Number+DOB: " + pc);
        return pc;
    }

    // 7. Find Pancard by Person ID (association)
    public Pancard findPancardByPersonId(int personId) {
        EntityManager em = emf.createEntityManager();
        Pancard pc = em.createQuery(
                "SELECT p.pancard FROM Person p WHERE p.id = :pid", Pancard.class)
                .setParameter("pid", personId)
                .getSingleResult();
        em.close();
        System.out.println("7. Find Pancard by Person ID: " + pc);
        return pc;
    }

    // 8. Find Pancard by Person Phone (association)
    public Pancard findPancardByPersonPhone(String phone) {
        EntityManager em = emf.createEntityManager();
        Pancard pc = em.createQuery(
                "SELECT p.pancard FROM Person p WHERE p.phone = :phone", Pancard.class)
                .setParameter("phone", phone)
                .getSingleResult();
        em.close();
        System.out.println("8. Find Pancard by Person Phone: " + pc);
        return pc;
    }

    // 9. Find Person by Pancard ID (association)
    public Person findPersonByPancardId(int pancardId) {
        EntityManager em = emf.createEntityManager();
        Person p = em.createQuery(
                "SELECT p FROM Person p WHERE p.pancard.id = :pid", Person.class)
                .setParameter("pid", pancardId)
                .getSingleResult();
        em.close();
        System.out.println("9. Find Person by Pancard ID: " + p);
        return p;
    }

    // 10. Find Person by Pancard Number (association)
    public Person findPersonByPancardNumber(String number) {
        EntityManager em = emf.createEntityManager();
        Person p = em.createQuery(
                "SELECT p FROM Person p WHERE p.pancard.number = :number", Person.class)
                .setParameter("number", number)
                .getSingleResult();
        em.close();
        System.out.println("10. Find Person by Pancard Number: " + p);
        return p;
    }

    // 11. Find Person by Pancard Number and DOB (association)
    public Person findPersonByPancardNumberAndDob(String number, LocalDate dob) {
        EntityManager em = emf.createEntityManager();
        Person p = em.createQuery(
                "SELECT p FROM Person p WHERE p.pancard.number = :number " +
                "AND p.pancard.dateOfBirth = :dob", Person.class)
                .setParameter("number", number)
                .setParameter("dob", dob)
                .getSingleResult();
        em.close();
        System.out.println("11. Find Person by Pancard Number+DOB: " + p);
        return p;
    }

    // Save Person (cascades to Pancard automatically) which is recamended insted of creating all the objects for the child class  
    public void savePerson(Person person) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(person);
        em.getTransaction().commit();
        em.close();
        System.out.println("Saved: " + person);
    }
}