package manyToOne;

import java.util.List;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        QuestionAnswerDAO dao = new QuestionAnswerDAO();
        Scanner sc = new Scanner(System.in);

        while (true) {

            System.out.println("\n====== ManyToOne Uni (Question - Answer) ======");
            System.out.println("1. Find Question by ID");
            System.out.println("2. Find Question by Question");
            System.out.println("3. Find Answer by ID");
            System.out.println("4. Find Answer by Answer");
            System.out.println("5. Find Answers by Question ID");
            System.out.println("6. Find Answers by Question");
            System.out.println("7. Find Question by Answer ID");
            System.out.println("0. Exit");
            System.out.print("Enter Choice : ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {

                switch (choice) {

                case 1:
                    System.out.print("Enter Question ID : ");
                    int qid = sc.nextInt();
                    sc.nextLine();
                    dao.findQuestionById(qid);
                    break;

                case 2:
                    System.out.print("Enter Question : ");
                    String question = sc.nextLine();
                    List<QuestionData> qlist = dao.findQuestionByQuestion(question);
                    if (qlist.isEmpty())
                        System.out.println("No Question Found");
                    break;

                case 3:
                    System.out.print("Enter Answer ID : ");
                    int aid = sc.nextInt();
                    sc.nextLine();
                    dao.findAnswerById(aid);
                    break;

                case 4:
                    System.out.print("Enter Answer : ");
                    String ans = sc.nextLine();
                    List<AnswerData> alist = dao.findAnswerByAnswer(ans);
                    if (alist.isEmpty())
                        System.out.println("No Answer Found");
                    break;

                case 5:
                    System.out.print("Enter Question ID : ");
                    int id = sc.nextInt();
                    sc.nextLine();
                    List<AnswerData> list = dao.findAnswerByQuestionId(id);
                    if (list.isEmpty())
                        System.out.println("No Answers Found");
                    break;

                case 6:
                    System.out.print("Enter Question : ");
                    String q = sc.nextLine();
                    List<AnswerData> list2 = dao.findAnswerByQuestion(q);
                    if (list2.isEmpty())
                        System.out.println("No Answers Found");
                    break;

                case 7:
                    System.out.print("Enter Answer ID : ");
                    int ansId = sc.nextInt();
                    sc.nextLine();
                    dao.findQuestionByAnswerId(ansId);
                    break;

                case 0:
                    System.out.println("Thank You");
                    sc.close();
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
                }

            } catch (Exception e) {
                System.out.println("Not Found / Error : " + e.getMessage());
            }

        }

    }

}