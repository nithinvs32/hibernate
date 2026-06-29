package manyToOne;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class InsertData {

	public static void main(String[] args) {

		EntityManagerFactory emf = Persistence.createEntityManagerFactory("myunit");

		EntityManager em = emf.createEntityManager();

		em.getTransaction().begin();

		// Question 1
		QuestionData q1 = new QuestionData();
		q1.setQuestion("What is Java?");

		AnswerData a1 = new AnswerData();
		a1.setAnswer("Java is a Programming Language.");
		a1.setQuestion(q1);

		AnswerData a2 = new AnswerData();
		a2.setAnswer("Java is Platform Independent.");
		a2.setQuestion(q1);

		AnswerData a3 = new AnswerData();
		a3.setAnswer("Java follows OOP Concepts.");
		a3.setQuestion(q1);

		// Question 2
		QuestionData q2 = new QuestionData();
		q2.setQuestion("What is Hibernate?");

		AnswerData a4 = new AnswerData();
		a4.setAnswer("Hibernate is an ORM Framework.");
		a4.setQuestion(q2);

		AnswerData a5 = new AnswerData();
		a5.setAnswer("Hibernate reduces JDBC code.");
		a5.setQuestion(q2);

		// Question 3
		QuestionData q3 = new QuestionData();
		q3.setQuestion("What is JPA?");

		AnswerData a6 = new AnswerData();
		a6.setAnswer("JPA is a Specification.");
		a6.setQuestion(q3);

		AnswerData a7 = new AnswerData();
		a7.setAnswer("Hibernate implements JPA.");
		a7.setQuestion(q3);

		// Persist Answers (Cascade saves Questions)
		em.persist(a1);
		em.persist(a2);
		em.persist(a3);

		em.persist(a4);
		em.persist(a5);

		em.persist(a6);
		em.persist(a7);

		em.getTransaction().commit();

		em.close();
		emf.close();

		System.out.println("Data Inserted Successfully");
	}

}