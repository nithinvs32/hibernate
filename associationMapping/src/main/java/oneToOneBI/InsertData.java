package oneToOneBI;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;

public class InsertData {
	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("myunit");
		EntityManager em = emf.createEntityManager();
		em.getTransaction().begin();

		// Record 1
		User u1 = new User("Ravi Kumar", "9876543210");
		Aadhar a1 = new Aadhar("1234 5678 9012", LocalDate.of(1995, 6, 15));
		a1.setUser(u1); // set both sides
		u1.setAadhar(a1);
		em.persist(u1); // persist User first (no cascade from User side)
		em.persist(a1); // then Aadhar (has @JoinColumn FK)

		// Record 2
		User u2 = new User("Priya Singh", "9123456780");
		Aadhar a2 = new Aadhar("9876 5432 1098", LocalDate.of(1990, 3, 22));
		a2.setUser(u2);
		u2.setAadhar(a2);
		em.persist(u2);
		em.persist(a2);

		// Record 3
		User u3 = new User("Arjun Mehta", "9999988888");
		Aadhar a3 = new Aadhar("1111 2222 3333", LocalDate.of(2000, 1, 10));
		a3.setUser(u3);
		u3.setAadhar(a3);
		em.persist(u3);
		em.persist(a3);

		em.getTransaction().commit();
		em.close();
		emf.close();

		System.out.println("3 Users with Aadhar cards inserted successfully!");
	}
}
