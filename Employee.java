import java.util.*;
import java.io.*;

class Employee {
    int id;
    String name;
    String department;
    double salary;

    Employee(int id, String name, String department, double salary) {
        this.id = id;
        this.name = name;
        this.department = department;
        this.salary = salary;
    }

    void display() {
        System.out.println("ID: " + id);
        System.out.println("Name: " + name);
        System.out.println("Department: " + department);
        System.out.println("Salary: " + salary);
        System.out.println("-------------------");
    }
}

public class EmployeeManagementSystem {

    public static void main(String[] args) {

        ArrayList<Employee> employees = new ArrayList<>();
        Scanner sc = new Scanner(System.in);

        try {
            System.out.print("Enter number of employees: ");
            int n = sc.nextInt();
            sc.nextLine();

            for (int i = 0; i < n; i++) {

                System.out.println("\nEnter Employee Details:");

                System.out.print("Enter ID: ");
                int id = sc.nextInt();
                sc.nextLine();

                System.out.print("Enter Name: ");
                String name = sc.nextLine();

                System.out.print("Enter Department: ");
                String department = sc.nextLine();

                System.out.print("Enter Salary: ");
                double salary = sc.nextDouble();
                sc.nextLine();

                if (id <= 0 || salary < 0 ||
                    name.trim().isEmpty() ||
                    department.trim().isEmpty()) {
                    throw new IllegalArgumentException("Invalid Employee Details!");
                }

                employees.add(new Employee(id, name, department, salary));
            }

            // Save employee details into file
            FileWriter fw = new FileWriter("employees.txt");

            for (Employee e : employees) {
                fw.write(e.id + "," + e.name + "," +
                         e.department + "," + e.salary + "\n");
            }

            fw.close();

            System.out.println("\nData saved successfully!");

            // Load employee details from file
            Scanner fileReader = new Scanner(new File("employees.txt"));

            System.out.println("\nEmployee Details from File:");

            while (fileReader.hasNextLine()) {
                String line = fileReader.nextLine();
                String[] data = line.split(",");

                Employee e = new Employee(
                    Integer.parseInt(data[0]),
                    data[1],
                    data[2],
                    Double.parseDouble(data[3])
                );

                e.display();
            }

            fileReader.close();

        } catch (InputMismatchException e) {
            System.out.println("Error: Please enter valid input!");
        } catch (IllegalArgumentException e) {
            System.out.println(e.getMessage());
        } catch (IOException e) {
            System.out.println("File Error: " + e.getMessage());
        } catch (Exception e) {
            System.out.println("Error: " + e.getMessage());
        } finally {
            sc.close();
        }
    }
}
