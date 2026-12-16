import java.io.FileInputStream;
import java.io.FileOutputStream;
import java.io.IOException;
import java.io.ObjectInputStream;
import java.io.ObjectOutputStream;
import java.util.ArrayList;
import java.util.Comparator;
import java.util.HashMap;
import java.util.HashSet;
import java.util.Iterator;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class EmployeeService {
    private static final String DATA_FILE = "employees.dat";

    private final List<Employee> employees = new ArrayList<>();
    private final Map<Integer, Employee> employeeMap = new HashMap<>();
    private final Set<Integer> employeeIds = new HashSet<>();

    public EmployeeService() {
        loadEmployees();
    }

    @SuppressWarnings("unchecked")
    private void loadEmployees() {
        try (ObjectInputStream input = new ObjectInputStream(
                new FileInputStream(DATA_FILE))) {
            List<Employee> savedEmployees = (List<Employee>) input.readObject();
            employees.addAll(savedEmployees);
            rebuildIndexes();
            System.out.println("Loaded " + employees.size() + " employee(s) from "
                    + DATA_FILE + ".");
        } catch (java.io.FileNotFoundException ex) {
            // First run: the data file will be created on the first save.
        } catch (IOException | ClassNotFoundException | ClassCastException ex) {
            System.out.println("Warning: Could not load employee data: " + ex.getMessage());
        }
    }

    private void rebuildIndexes() {
        employeeMap.clear();
        employeeIds.clear();
        for (Employee employee : employees) {
            employeeMap.put(employee.getId(), employee);
            employeeIds.add(employee.getId());
        }
    }

    private void saveEmployees() {
        try (ObjectOutputStream output = new ObjectOutputStream(
                new FileOutputStream(DATA_FILE))) {
            output.writeObject(employees);
            output.flush();
        } catch (IOException ex) {
            throw new IllegalStateException("Could not save employee data to "
                    + DATA_FILE + ": " + ex.getMessage(), ex);
        }
    }

    public void addEmployee(Employee employee)
            throws DuplicateEmployeeException, InvalidSalaryException {
        if (employee == null) throw new IllegalArgumentException("Employee cannot be null.");
        if (employee.getSalary() <= 0)
            throw new InvalidSalaryException("Salary must be greater than zero.");
        if (employeeIds.contains(employee.getId()))
            throw new DuplicateEmployeeException(
                    "Employee ID " + employee.getId() + " already exists.");

        employees.add(employee);
        employeeMap.put(employee.getId(), employee);
        employeeIds.add(employee.getId());
        saveEmployees();
    }

    public Employee searchEmployee(int id) throws EmployeeNotFoundException {
        Employee employee = employeeMap.get(id);
        if (employee == null)
            throw new EmployeeNotFoundException("Employee not found with ID: " + id);
        return employee;
    }

    public void updateSalary(int id, double newSalary)
            throws EmployeeNotFoundException, InvalidSalaryException {
        Employee employee = searchEmployee(id);
        if (newSalary <= 0 || Double.isNaN(newSalary) || Double.isInfinite(newSalary))
            throw new InvalidSalaryException("Salary must be greater than zero.");
        employee.setSalary(newSalary);
        saveEmployees();
    }

    public void deleteEmployee(int id) throws EmployeeNotFoundException {
        Employee employee = searchEmployee(id);
        employees.remove(employee);
        employeeMap.remove(id);
        employeeIds.remove(id);
        saveEmployees();
    }

    public void displayAllEmployees() {
        if (employees.isEmpty()) {
            System.out.println("No employee records found.");
            return;
        }
        Iterator<Employee> iterator = employees.iterator();
        while (iterator.hasNext()) System.out.println(iterator.next());
    }

    public void displaySortedBySalary() {
        List<Employee> sorted = new ArrayList<>(employees);
        sorted.sort(Comparator.naturalOrder());
        sorted.forEach(System.out::println);
    }

    public void displaySortedByName() {
        List<Employee> sorted = new ArrayList<>(employees);
        sorted.sort(Comparator.comparing(Employee::getName,
                String.CASE_INSENSITIVE_ORDER));
        sorted.forEach(System.out::println);
    }

    public void displayByDepartment(String department) {
        boolean found = false;
        for (Employee employee : employees) {
            if (employee.getDepartment().equalsIgnoreCase(department.trim())) {
                System.out.println(employee);
                found = true;
            }
        }
        if (!found) System.out.println("No employees found in that department.");
    }

    public int getEmployeeCount() {
        return employees.size();
    }
}
