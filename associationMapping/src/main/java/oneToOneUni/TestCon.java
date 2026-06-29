package oneToOneUni;

import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class TestCon {
	public static void main(String[] args) {
		EntityManagerFactory emf = Persistence.createEntityManagerFactory("myunit");
		System.out.println(emf);
	}

}
