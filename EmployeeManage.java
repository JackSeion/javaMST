import java.util.LinkedList;
import java.util.Scanner;

class Employee {
    int id;
    String name;
    double salary;

    Employee(int i, String n, double s) {
        id = i;
        name = n;
        salary = s;
    }

    void show() {
        System.out.println("Employee ID: " + id + ", Name: " + name + ", Salary: " + salary);
    }
}

public class EmployeeManage {
    public static void main(String[] args) {
        LinkedList<Employee> list = new LinkedList<>();
        Scanner sc = new Scanner(System.in);

        while (true) {
            System.out.println("\n1. ADD");
            System.out.println("2. SEARCH");
            System.out.println("3. DISPLAY");
            System.out.println("4. REMOVE");
            System.out.println("5. EXIT");
            System.out.print("Enter your choice: ");
            int choice = sc.nextInt();

            if (choice == 1) {
                System.out.print("Enter Employee ID: ");
                int id = sc.nextInt();
                sc.nextLine();
                System.out.print("Enter Employee Name: ");
                String name = sc.nextLine();
                System.out.print("Enter Employee Salary: ");
                double salary = sc.nextDouble();
                list.add(new Employee(id, name, salary));
                System.out.println("Employee added");
            } 
            else if (choice == 2) {
                System.out.print("Enter ID to search: ");
                int searchId = sc.nextInt();
                boolean found = false;
                for (Employee e : list) {
                    if (e.id == searchId) {
                        System.out.println("Employee found:");
                        e.show();
                        found = true;
                        break;
                    }
                }
                if (!found) System.out.println("Employee not found");
            } 
            else if (choice == 3) {
                if (list.isEmpty()) System.out.println("No employees available");
                else {
                    for (Employee e : list) e.show();
                }
            } 
            else if (choice == 4) {
                System.out.print("Enter ID to remove: ");
                int removeId = sc.nextInt();
                boolean removed = false;
                for (Employee e : list) {
                    if (e.id == removeId) {
                        list.remove(e);
                        System.out.println("Employee removed");
                        removed = true;
                        break;
                    }
                }
                if (!removed) System.out.println("Employee not found");
            } 
            else if (choice == 5) {
                System.out.println("ENDED");
                break;
            } 
            else {
                System.out.println("Invalid");
            }
        }
        sc.close();
    }
}