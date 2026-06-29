package oneToMany;

import java.util.List;
import java.util.Scanner;

public class MainApp {

	public static void main(String[] args) {

		DeptEmpDAO dao = new DeptEmpDAO();
		Scanner sc = new Scanner(System.in);

		while (true) {
			System.out.println("\n====== OneToMany Uni (Department - Employee) ======");
			System.out.println(" 1.  Find Department by ID");
			System.out.println(" 2.  Find Department by Name (dname)");
			System.out.println(" 3.  Find Department by Location");
			System.out.println(" 4.  Find Employee by ID");
			System.out.println(" 5.  Find Employees by Name");
			System.out.println(" 6.  Find Employees by Salary");
			System.out.println(" 7.  Find Employees by Department ID");
			System.out.println(" 8.  Find Employees by Dept ID and Name");
			System.out.println(" 9.  Find Employees by Dept ID and Location");
			System.out.println("10.  Find Department by Employee ID");
			System.out.println(" 0.  Exit");
			System.out.print("Enter choice: ");

			int choice = sc.nextInt();
			sc.nextLine();

			try {
				switch (choice) {
				case 1: {
					System.out.print("Enter Dept ID (deptno): ");
					int id = sc.nextInt();
					sc.nextLine();
					dao.findDeptById(id);
					break;
				}
				case 2: {
					System.out.print("Enter Dept Name (dname): ");
					String name = sc.nextLine();
					List<Department> list = dao.findDeptByName(name);
					if (list.isEmpty())
						System.out.println("No dept found.");
					break;
				}
				case 3: {
					System.out.print("Enter Location: ");
					String loc = sc.nextLine();
					List<Department> list = dao.findDeptByLocation(loc);
					if (list.isEmpty())
						System.out.println("No dept found.");
					break;
				}
				case 4: {
					System.out.print("Enter Employee ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					dao.findEmpById(id);
					break;
				}
				case 5: {
					System.out.print("Enter Employee Name: ");
					String name = sc.nextLine();
					List<Employee> list = dao.findEmpByName(name);
					if (list.isEmpty())
						System.out.println("No employee found.");
					break;
				}
				case 6: {
					System.out.print("Enter Salary: ");
					double sal = sc.nextDouble();
					sc.nextLine();
					List<Employee> list = dao.findEmpBySalary(sal);
					if (list.isEmpty())
						System.out.println("No employee found.");
					break;
				}
				case 7: {
					System.out.print("Enter Dept ID (deptno): ");
					int id = sc.nextInt();
					sc.nextLine();
					List<Employee> list = dao.findEmpByDeptId(id);
					if (list.isEmpty())
						System.out.println("No employees found.");
					break;
				}
				case 8: {
					System.out.print("Enter Dept ID (deptno): ");
					int id = sc.nextInt();
					sc.nextLine();
					System.out.print("Enter Dept Name (dname): ");
					String name = sc.nextLine();
					List<Employee> list = dao.findEmpByDeptIdAndName(id, name);
					if (list.isEmpty())
						System.out.println("No employees found.");
					break;
				}
				case 9: {
					System.out.print("Enter Dept ID (deptno): ");
					int id = sc.nextInt();
					sc.nextLine();
					System.out.print("Enter Location: ");
					String loc = sc.nextLine();
					List<Employee> list = dao.findEmpByDeptIdAndLocation(id, loc);
					if (list.isEmpty())
						System.out.println("No employees found.");
					break;
				}
				case 10: {
					System.out.print("Enter Employee ID: ");
					int id = sc.nextInt();
					sc.nextLine();
					dao.findDeptByEmpId(id);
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