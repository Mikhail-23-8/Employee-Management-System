import java.util.InputMismatchException;
import java.util.Scanner;

public class Main {
    private static final Scanner scanner = new Scanner(System.in);
    private static final EmployeeService service = new EmployeeService();

    public static void main(String[] args) {
        boolean running = true;

        while (running) {
            printMenu();
            try {
                int choice = readInt("Enter your choice: ");
                switch (choice) {
                    case 1: addEmployee(); break;
                    case 2: service.displayAllEmployees(); break;
                    case 3: searchEmployee(); break;
                    case 4: updateSalary(); break;
                    case 5: deleteEmployee(); break;
                    case 6: service.displaySortedBySalary(); break;
                    case 7: service.displaySortedByName(); break;
                    case 8:
                        System.out.print("Enter department: ");
                        service.displayByDepartment(scanner.nextLine());
                        break;
                    case 9:
                        System.out.println("Total employees: " + service.getEmployeeCount());
                        break;
                    case 0:
                        running = false;
                        System.out.println("Thank you for using Employee Management System!");
                        break;
                    default:
                        System.out.println("Please enter a valid menu option.");
                }
            } catch (InputMismatchException ex) {
                System.out.println("Invalid input. Please enter the correct data type.");
                scanner.nextLine(); // Clear invalid input.
            } catch (DuplicateEmployeeException | InvalidSalaryException
                     | EmployeeNotFoundException ex) {
                System.out.println("Exception: " + ex.getMessage());
            } catch (IllegalStateException ex) {
                System.out.println("Exception: " + ex.getMessage());
            } catch (IllegalArgumentException ex) {
                System.out.println("Exception: " + ex.getMessage());
            } finally {
                System.out.println("----------------------------------------");
            }
        }

        scanner.close();
    }

    private static void printMenu() {
        System.out.println("\\n===== EMPLOYEE MANAGEMENT SYSTEM =====");
        System.out.println("1. Add employee");
        System.out.println("2. View all employees");
        System.out.println("3. Search employee by ID");
        System.out.println("4. Update employee salary");
        System.out.println("5. Delete employee");
        System.out.println("6. Sort employees by salary");
        System.out.println("7. Sort employees by name");
        System.out.println("8. View employees by department");
        System.out.println("9. Count employees");
        System.out.println("0. Exit");
    }

    private static void addEmployee()
            throws DuplicateEmployeeException, InvalidSalaryException {
        int id = readInt("Enter employee ID: ");
        System.out.print("Enter employee name: ");
        String name = scanner.nextLine();
        System.out.print("Enter department: ");
        String department = scanner.nextLine();
        double salary = readDouble("Enter base salary: ");

        System.out.println("1. Permanent employee");
        System.out.println("2. Contract employee");
        int type = readInt("Choose employee type: ");

        Employee employee;
        if (type == 1) {
            double bonus = readDouble("Enter bonus: ");
            employee = new PermanentEmployee(id, name, department, salary, bonus);
        } else if (type == 2) {
            int months = readInt("Enter contract duration in months: ");
            employee = new ContractEmployee(id, name, department, salary, months);
        } else {
            System.out.println("Unknown employee type. Employee was not added.");
            return;
        }

        service.addEmployee(employee);
        System.out.println("Employee added successfully.");
    }

    private static void searchEmployee() throws EmployeeNotFoundException {
        int id = readInt("Enter employee ID to search: ");
        System.out.println(service.searchEmployee(id));
    }

    private static void updateSalary()
            throws EmployeeNotFoundException, InvalidSalaryException {
        int id = readInt("Enter employee ID: ");
        double salary = readDouble("Enter new base salary: ");
        service.updateSalary(id, salary);
        System.out.println("Salary updated successfully.");
    }

    private static void deleteEmployee() throws EmployeeNotFoundException {
        int id = readInt("Enter employee ID to delete: ");
        service.deleteEmployee(id);
        System.out.println("Employee deleted successfully.");
    }

    private static int readInt(String prompt) {
        System.out.print(prompt);
        int value = scanner.nextInt();
        scanner.nextLine(); // Consume the newline.
        return value;
    }

    private static double readDouble(String prompt) {
        System.out.print(prompt);
        double value = scanner.nextDouble();
        scanner.nextLine(); // Consume the newline.
        return value;
    }
}
