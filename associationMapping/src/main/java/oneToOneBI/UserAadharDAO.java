package oneToOneBI;

import javax.persistence.*;
import java.time.LocalDate;
import java.util.List;

public class UserAadharDAO {

    private static EntityManagerFactory emf =
            Persistence.createEntityManagerFactory("myunit");

    // 1. Find User by ID
    public User findUserById(int id) {
        EntityManager em = emf.createEntityManager();
        User u = em.find(User.class, id);
        em.close();
        System.out.println("1. Find User by ID: " + u);
        return u;
    }

    // 2. Find User by Name
    public List<User> findUserByName(String name) {
        EntityManager em = emf.createEntityManager();
        List<User> list = em.createQuery(
                "SELECT u FROM User u WHERE u.name = :name", User.class)
                .setParameter("name", name)
                .getResultList();
        em.close();
        System.out.println("2. Find User by Name: " + list);
        return list;
    }

    // 3. Find User by Phone
    public User findUserByPhone(String phone) {
        EntityManager em = emf.createEntityManager();
        User u = em.createQuery(
                "SELECT u FROM User u WHERE u.phone = :phone", User.class)
                .setParameter("phone", phone)
                .getSingleResult();
        em.close();
        System.out.println("3. Find User by Phone: " + u);
        return u;
    }

    // 4. Find User by Aadhar ID (via association - Bidirectional)
    public User findUserByAadharId(int aadharId) {
        EntityManager em = emf.createEntityManager();
        User u = em.createQuery(
                "SELECT a.user FROM Aadhar a WHERE a.id = :aid", User.class)
                .setParameter("aid", aadharId)
                .getSingleResult();
        em.close();
        System.out.println("4. Find User by Aadhar ID: " + u);
        return u;
    }

    // 5. Find User by Aadhar Number (via association - Bidirectional)
    public User findUserByAadharNumber(String number) {
        EntityManager em = emf.createEntityManager();
        User u = em.createQuery(
                "SELECT a.user FROM Aadhar a WHERE a.number = :number", User.class)
                .setParameter("number", number)
                .getSingleResult();
        em.close();
        System.out.println("5. Find User by Aadhar Number: " + u);
        return u;
    }

    // 6. Find User by Aadhar Number and Date of Birth (via association)
    public User findUserByAadharNumberAndDob(String number, LocalDate dob) {
        EntityManager em = emf.createEntityManager();
        User u = em.createQuery(
                "SELECT a.user FROM Aadhar a WHERE a.number = :number " +
                "AND a.dateOfBirth = :dob", User.class)
                .setParameter("number", number)
                .setParameter("dob", dob)
                .getSingleResult();
        em.close();
        System.out.println("6. Find User by Aadhar Number+DOB: " + u);
        return u;
    }

    // ─── AADHAR QUERIES ───────────────────────────────────────────

    // 7. Find Aadhar by ID
    public Aadhar findAadharById(int id) {
        EntityManager em = emf.createEntityManager();
        Aadhar a = em.find(Aadhar.class, id);
        em.close();
        System.out.println("7. Find Aadhar by ID: " + a);
        return a;
    }

    // 8. Find Aadhar by Number
    public Aadhar findAadharByNumber(String number) {
        EntityManager em = emf.createEntityManager();
        Aadhar a = em.createQuery(
                "SELECT a FROM Aadhar a WHERE a.number = :number", Aadhar.class)
                .setParameter("number", number)
                .getSingleResult();
        em.close();
        System.out.println("8. Find Aadhar by Number: " + a);
        return a;
    }

    // 9. Find Aadhar by Number and Date of Birth
    public Aadhar findAadharByNumberAndDob(String number, LocalDate dob) {
        EntityManager em = emf.createEntityManager();
        Aadhar a = em.createQuery(
                "SELECT a FROM Aadhar a WHERE a.number = :number " +
                "AND a.dateOfBirth = :dob", Aadhar.class)
                .setParameter("number", number)
                .setParameter("dob", dob)
                .getSingleResult();
        em.close();
        System.out.println("9. Find Aadhar by Number+DOB: " + a);
        return a;
    }

    // 10. Find Aadhar by User ID (via association - Bidirectional)
    public Aadhar findAadharByUserId(int userId) {
        EntityManager em = emf.createEntityManager();
        Aadhar a = em.createQuery(
                "SELECT a FROM Aadhar a WHERE a.user.id = :uid", Aadhar.class)
                .setParameter("uid", userId)
                .getSingleResult();
        em.close();
        System.out.println("10. Find Aadhar by User ID: " + a);
        return a;
    }

    // 11. Find Aadhar by User Phone (via association - Bidirectional)
    public Aadhar findAadharByUserPhone(String phone) {
        EntityManager em = emf.createEntityManager();
        Aadhar a = em.createQuery(
                "SELECT a FROM Aadhar a WHERE a.user.phone = :phone", Aadhar.class)
                .setParameter("phone", phone)
                .getSingleResult();
        em.close();
        System.out.println("11. Find Aadhar by User Phone: " + a);
        return a;
    }

    // 12. Find Aadhar by User Name and Phone (via association - Bidirectional)
    public Aadhar findAadharByUserNameAndPhone(String name, String phone) {
        EntityManager em = emf.createEntityManager();
        Aadhar a = em.createQuery(
                "SELECT a FROM Aadhar a WHERE a.user.name = :name " +
                "AND a.user.phone = :phone", Aadhar.class)
                .setParameter("name", name)
                .setParameter("phone", phone)
                .getSingleResult();
        em.close();
        System.out.println("12. Find Aadhar by User Name+Phone: " + a);
        return a;
    }

    // Save Aadhar (cascades to User)
    public void saveAadhar(Aadhar aadhar) {
        EntityManager em = emf.createEntityManager();
        em.getTransaction().begin();
        em.persist(aadhar);
        em.getTransaction().commit();
        em.close();
        System.out.println("Saved: " + aadhar);
    }
}