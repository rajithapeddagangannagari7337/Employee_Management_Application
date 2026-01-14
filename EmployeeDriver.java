package org.tk;

import org.tk.dao.EmployeeDao;
import org.tk.dto.Employee;

import java.sql.SQLException;
import java.util.List;
import java.util.Scanner;

public class EmployeeDriver {

    public static void main(String[] args) throws SQLException {

        EmployeeDao dao = new EmployeeDao();
        dao.createEmployeeTable();

        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n--- Employee Management ---");
            System.out.println("1. Add Employee");
            System.out.println("2. View Employees");
            System.out.println("3. Update Employee");
            System.out.println("4. Delete Employee");
            System.out.println("5. Exit");
            System.out.print("Enter your choice: ");
            int choice = Integer.parseInt(sc.nextLine());

            switch (choice) {

                case 1:
                    System.out.print("Id:");
                    int id = Integer.parseInt(sc.nextLine());
                    System.out.print("Name: ");
                    String name = sc.nextLine();
                    System.out.print("Department: ");
                    String dept = sc.nextLine();
                    System.out.print("Job Title: ");
                    String job = sc.nextLine();
                    System.out.print("Age: ");
                    int age = Integer.parseInt(sc.nextLine());

                    dao.insertEmployee(new Employee(id, name, dept, job, age));
                    System.out.println("Employee Added");
                    break;

                case 2:
                    List<Employee> list = dao.getAllEmployees();
                    list.forEach(System.out::println);
                    break;

                case 3:
                    System.out.print("ID: ");
                    int uid = Integer.parseInt(sc.nextLine());
                    System.out.print("Name: ");
                    name = sc.nextLine();
                    System.out.print("Department: ");
                    dept = sc.nextLine();
                    System.out.print("Job Title: ");
                    job = sc.nextLine();
                    System.out.print("Age: ");
                    age = Integer.parseInt(sc.nextLine());

                    dao.updateEmployee(new Employee(uid, name, dept, job, age));
                    System.out.println("Employee Updated");
                    break;

                case 4:
                    System.out.print("Enter ID: ");
                    int did = Integer.parseInt(sc.nextLine());
                    dao.deleteEmployee(did);
                    System.out.println("Employee Deleted");
                    break;

                case 5:
                    System.exit(0);

                default:
                    System.out.println("Invalid Choice");
            }
        }
    }
}
