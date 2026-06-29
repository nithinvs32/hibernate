package oneToOneBI;

import java.time.LocalDate;
import java.util.List;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {

		UserAadharDAO dao = new UserAadharDAO();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n====== OneToOne Bidirectional (User - Aadhar) ======");
			System.out.println(" 1.  Find User by ID");
			System.out.println(" 2.  Find User by Name");
			System.out.println(" 3.  Find User by Phone");
			System.out.println(" 4.  Find User by Aadhar ID");
			System.out.println(" 5.  Find User by Aadhar Number");
			System.out.println(" 6.  Find User by Aadhar Number and Date of Birth");
			System.out.println(" 7.  Find Aadhar by ID");
			System.out.println(" 8.  Find Aadhar by Number");
			System.out.println(" 9.  Find Aadhar by Number and Date of Birth");
			System.out.println("10.  Find Aadhar by User ID");
			System.out.println("11.  Find Aadhar by User Phone");
			System.out.println("12.  Find Aadhar by User Name and Phone");
			System.out.println(" 0.  Exit");
			System.out.print("Enter choice: ");

			int choice = sc.nextInt();
			sc.nextLine();

			try {
				switch (choice) {
				case 1: {
					System.out.print("Enter User ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					dao.findUserById(id);
					break;
				}
				case 2: {
					System.out.print("Enter User Name: ");
					String name = sc.nextLine();
					List<User> list = dao.findUserByName(name);
					if (list.isEmpty())
						System.out.println("No user found.");
					break;
				}
				case 3: {
					System.out.print("Enter User Phone: ");
					String phone = sc.nextLine();
					dao.findUserByPhone(phone);
					break;
				}
				case 4: {
					System.out.print("Enter Aadhar ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					dao.findUserByAadharId(id);
					break;
				}
				case 5: {
					System.out.print("Enter Aadhar Number: ");
					String num = sc.nextLine();
					dao.findUserByAadharNumber(num);
					break;
				}
				case 6: {
					System.out.print("Enter Aadhar Number: ");
					String num = sc.nextLine();
					System.out.print("Enter DOB (YYYY-MM-DD): ");
					LocalDate dob = LocalDate.parse(sc.nextLine());
					dao.findUserByAadharNumberAndDob(num, dob);
					break;
				}
				case 7: {
					System.out.print("Enter Aadhar ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					dao.findAadharById(id);
					break;
				}
				case 8: {
					System.out.print("Enter Aadhar Number: ");
					String num = sc.nextLine();
					dao.findAadharByNumber(num);
					break;
				}
				case 9: {
					System.out.print("Enter Aadhar Number: ");
					String num = sc.nextLine();
					System.out.print("Enter DOB (YYYY-MM-DD): ");
					LocalDate dob = LocalDate.parse(sc.nextLine());
					dao.findAadharByNumberAndDob(num, dob);
					break;
				}
				case 10: {
					System.out.print("Enter User ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					dao.findAadharByUserId(id);
					break;
				}
				case 11: {
					System.out.print("Enter User Phone: ");
					String phone = sc.nextLine();
					dao.findAadharByUserPhone(phone);
					break;
				}
				case 12: {
					System.out.print("Enter User Name: ");
					String name = sc.nextLine();
					System.out.print("Enter User Phone: ");
					String phone = sc.nextLine();
					dao.findAadharByUserNameAndPhone(name, phone);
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
}
