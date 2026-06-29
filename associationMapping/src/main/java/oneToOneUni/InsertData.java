package oneToOneUni;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;
import java.time.LocalDate;

public class InsertData {
	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("myunit");
		EntityManager em = emf.createEntityManager();

		em.getTransaction().begin();

		// Person 1
		Pancard pc1 = new Pancard("ABCDE1234F", LocalDate.of(1995, 6, 15));
		Person p1 = new Person("Ravi Kumar", "9876543210", pc1);
		em.persist(p1);

		// Person 2
		Pancard pc2 = new Pancard("XYZPQ5678G", LocalDate.of(1990, 3, 22));
		Person p2 = new Person("Priya Singh", "9123456780", pc2);
		em.persist(p2);

		// Person 3
		Pancard pc3 = new Pancard("PQRST9999H", LocalDate.of(2000, 1, 10));
		Person p3 = new Person("Arjun Mehta", "9999988888", pc3);
		em.persist(p3);

		em.getTransaction().commit();
		em.close();
		emf.close();

		System.out.println("3 Persons with Pancards inserted successfully!");
	}
}
