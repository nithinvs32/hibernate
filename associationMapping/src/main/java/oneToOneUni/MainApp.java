package oneToOneUni;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MainApp {

    public static void main(String[] args) {

        PersonPancardDAO dao = new PersonPancardDAO();
        Scanner sc = new Scanner(System.in);

        // Insert sample data on first run
        insertSampleData(dao);

        while (true) {
            System.out.println("\n====== OneToOne JPA (Person - Pancard) MENU ======");
            System.out.println(" 1.  Find Person by ID");
            System.out.println(" 2.  Find Person by Name");
            System.out.println(" 3.  Find Person by Phone");
            System.out.println(" 4.  Find Pancard by ID");
            System.out.println(" 5.  Find Pancard by Number");
            System.out.println(" 6.  Find Pancard by Number and Date of Birth");
            System.out.println(" 7.  Find Pancard by Person ID");
            System.out.println(" 8.  Find Pancard by Person Phone");
            System.out.println(" 9.  Find Person by Pancard ID");
            System.out.println("10.  Find Person by Pancard Number");
            System.out.println("11.  Find Person by Pancard Number and Date of Birth");
            System.out.println(" 0.  Exit");
            System.out.print("Enter choice: ");

            int choice = sc.nextInt();
            sc.nextLine();

            try {
                switch (choice) {
                    case 1: {
                        System.out.print("Enter Person ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        dao.findPersonById(id);
                        break;
                    }
                    case 2: {
                        System.out.print("Enter Person Name: ");
                        String name = sc.nextLine();
                        List<Person> list = dao.findPersonByName(name);
                        if (list.isEmpty()) System.out.println("No person found.");
                        break;
                    }
                    case 3: {
                        System.out.print("Enter Person Phone: ");
                        String phone = sc.nextLine();
                        dao.findPersonByPhone(phone);
                        break;
                    }
                    case 4: {
                        System.out.print("Enter Pancard ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        dao.findPancardById(id);
                        break;
                    }
                    case 5: {
                        System.out.print("Enter Pancard Number: ");
                        String num = sc.nextLine();
                        dao.findPancardByNumber(num);
                        break;
                    }
                    case 6: {
                        System.out.print("Enter Pancard Number: ");
                        String num = sc.nextLine();
                        System.out.print("Enter DOB (YYYY-MM-DD): ");
                        LocalDate dob = LocalDate.parse(sc.nextLine());
                        dao.findPancardByNumberAndDob(num, dob);
                        break;
                    }
                    case 7: {
                        System.out.print("Enter Person ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        dao.findPancardByPersonId(id);
                        break;
                    }
                    case 8: {
                        System.out.print("Enter Person Phone: ");
                        String phone = sc.nextLine();
                        dao.findPancardByPersonPhone(phone);
                        break;
                    }
                    case 9: {
                        System.out.print("Enter Pancard ID: ");
                        int id = sc.nextInt(); sc.nextLine();
                        dao.findPersonByPancardId(id);
                        break;
                    }
                    case 10: {
                        System.out.print("Enter Pancard Number: ");
                        String num = sc.nextLine();
                        dao.findPersonByPancardNumber(num);
                        break;
                    }
                    case 11: {
                        System.out.print("Enter Pancard Number: ");
                        String num = sc.nextLine();
                        System.out.print("Enter DOB (YYYY-MM-DD): ");
                        LocalDate dob = LocalDate.parse(sc.nextLine());
                        dao.findPersonByPancardNumberAndDob(num, dob);
                        break;
                    }
                    case 0:
                        System.out.println("Exiting...");
                        sc.close();
                        System.exit(0);
                    default:
                        System.out.println("Invalid choice.");
                }
            } catch (Exception e) {
                System.out.println("Not found / Error: " + e.getMessage());
            }
        }
    }

    private static void insertSampleData(PersonPancardDAO dao) {
        // Only insert if DB is empty
        try {
            dao.findPersonById(1);
            System.out.println("Data already exists. Skipping insert.");
        } catch (Exception e) {
            Pancard pc1 = new Pancard("ABCDE1234F", LocalDate.of(1995, 6, 15));
            Pancard pc2 = new Pancard("XYZPQ5678G", LocalDate.of(1990, 3, 22));
            dao.savePerson(new Person("Ravi Kumar",  "9876543210", pc1));
            dao.savePerson(new Person("Priya Singh", "9123456780", pc2));
            System.out.println("Sample data inserted!");
        }
    }
}