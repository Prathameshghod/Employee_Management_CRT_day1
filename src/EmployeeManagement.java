import java.sql.Connection;
import java.util.Scanner;

public class EmployeeManagement {

    public static void main(String[] args) {

        Scanner sc = new Scanner(System.in);

        Connection con =
                DBConnection.getConnection();

        EmployeeService service =
                new EmployeeService(con);

        int choice;

        do {

            System.out.println("\n===== Employee Management =====");

            System.out.println("1. Insert Employee");
            System.out.println("2. Display Employees");
            System.out.println("3. Exit");

            System.out.print("Enter Choice: ");

            choice = sc.nextInt();

            switch (choice) {

                case 1:

                    System.out.print("Enter ID: ");
                    int id = sc.nextInt();

                    sc.nextLine();

                    System.out.print("Enter Name: ");
                    String name = sc.nextLine();

                    System.out.print("Enter Department: ");
                    String dept = sc.nextLine();

                    System.out.print("Enter Salary: ");
                    double salary = sc.nextDouble();

                    service.insert(
                            id, name, dept, salary);

                    break;

                case 2:

                    service.display();

                    break;

                case 3:

                    System.out.println("Program Ended");

                    break;

                default:

                    System.out.println("Invalid Choice");
            }

        } while (choice != 3);

        sc.close();
    }
}