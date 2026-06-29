package manyToOne;

import java.util.List;

import javax.persistence.EntityManager;
import javax.persistence.EntityManagerFactory;
import javax.persistence.Persistence;

public class QuestionAnswerDAO {

	private static EntityManagerFactory emf = Persistence.createEntityManagerFactory("myunit");

	// 1. Find Question by ID
	public QuestionData findQuestionById(int id) {
		EntityManager em = emf.createEntityManager();
		QuestionData q = em.find(QuestionData.class, id);
		em.close();
		return q;
	}

	// 2. Find Question by Question
	public List<QuestionData> findQuestionByQuestion(String question) {
		EntityManager em = emf.createEntityManager();

		List<QuestionData> list = em
				.createQuery("SELECT q FROM QuestionData q WHERE q.question=:question", QuestionData.class)
				.setParameter("question", question).getResultList();

		em.close();
		return list;
	}

	// 3. Find Answer by ID
	public AnswerData findAnswerById(int id) {
		EntityManager em = emf.createEntityManager();
		AnswerData ans = em.find(AnswerData.class, id);
		em.close();
		return ans;
	}

	// 4. Find Answer by Answer
	public List<AnswerData> findAnswerByAnswer(String answer) {
		EntityManager em = emf.createEntityManager();

		List<AnswerData> list = em.createQuery("SELECT a FROM AnswerData a WHERE a.answer=:answer", AnswerData.class)
				.setParameter("answer", answer).getResultList();

		em.close();
		return list;
	}

	// 5. Find Answers by Question ID
	public List<AnswerData> findAnswerByQuestionId(int qid) {

		EntityManager em = emf.createEntityManager();

		List<AnswerData> list = em.createQuery("SELECT a FROM AnswerData a WHERE a.question.qid=:qid", AnswerData.class)
				.setParameter("qid", qid).getResultList();

		em.close();
		return list;
	}

	// 6. Find Answers by Question
	public List<AnswerData> findAnswerByQuestion(String question) {

		EntityManager em = emf.createEntityManager();

		List<AnswerData> list = em
				.createQuery("SELECT a FROM AnswerData a WHERE a.question.question=:question", AnswerData.class)
				.setParameter("question", question).getResultList();

		em.close();
		return list;
	}

	// 7. Find Question by Answer ID
	public QuestionData findQuestionByAnswerId(int aid) {

		EntityManager em = emf.createEntityManager();

		QuestionData q = em.createQuery("SELECT a.question FROM AnswerData a WHERE a.aid=:aid", QuestionData.class)
				.setParameter("aid", aid).getSingleResult();

		em.close();
		return q;
	}

	// Save Answer (Question also saved because of Cascade.ALL)
	public void saveAnswer(AnswerData answer) {

		EntityManager em = emf.createEntityManager();

		em.getTransaction().begin();
		em.persist(answer);
		em.getTransaction().commit();

		em.close();
	}
}