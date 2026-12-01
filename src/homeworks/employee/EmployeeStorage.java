package homeworks.employee;

import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;

public class EmployeeStorage {

    private Employee[] employees;
    private int size;

    public EmployeeStorage() {
        employees = new Employee[10];
        size = 0;
    }

    public boolean add(Employee employee)
            throws DuplicateEmployeeException {

        if (searchById(employee.getEmployeeID()) != null) {
            throw new DuplicateEmployeeException(
                    "Employee with ID " + employee.getEmployeeID()
                            + " already exists."
            );
        }

        if (size == employees.length) {
            Employee[] newEmployees =
                    new Employee[employees.length * 2];

            for (int i = 0; i < size; i++) {
                newEmployees[i] = employees[i];
            }

            employees = newEmployees;
        }

        employees[size] = employee;
        size++;

        return true;
    }

    public void printAll() {

        if (size == 0) {
            System.out.println("No employees found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(employees[i]);
        }
    }

    public Employee searchById(String employeeID) {
        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeID().equals(employeeID)) {
                return employees[i];
            }
        }

        return null;
    }

    public void searchByCompany(String company) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getCompany().getName().equals(company)) {
                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found for company " + company);
        }
    }

    public void printByCompanyId(String companyId) {

        boolean found = false;

        for (int i = 0; i < size; i++) {

            if (employees[i].getCompany().getCompanyId().equals(companyId)) {
                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found for companyId " + companyId);
        }
    }

    public void searchByMinimumSalary(int minSalary) {

        boolean found = false;

        for (int i = 0; i < size; i++) {
            if (employees[i].getSalary() >= minSalary) {
                System.out.println(employees[i]);
                found = true;
            }
        }

        if (!found) {
            System.out.println("No employees found with this salary.");
        }
    }

    public void deleteById(String employeeID) {

        for (int i = 0; i < size; i++) {

            if (employees[i].getEmployeeID().equals(employeeID)) {

                for (int j = i; j < size - 1; j++) {
                    employees[j] = employees[j + 1];
                }

                employees[size - 1] = null;
                size--;

                System.out.println("Employee successfully deleted.");
                return;

            }

        }
        System.out.println("Employee not found.");
    }

    public int countEmployeesByCompanyId(String companyId) {
        int count = 0;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equals(companyId)) {
                count++;
            }
        }

        return count;
    }

    public int calculateTotalSalaryByCompanyId(String companyId) {
        int totalSalary = 0;

        for (int i = 0; i < size; i++) {
            if (employees[i].getCompany().getCompanyId().equals(companyId)) {
                totalSalary += employees[i].getSalary();
            }
        }

        return totalSalary;
    }

    public Employee findEmployeeWithHighestSalary() {
        if (size == 0) {
            return null;
        }

        Employee highestSalaryEmployee = employees[0];

        for (int i = 1; i < size; i++) {
            if (employees[i].getSalary() > highestSalaryEmployee.getSalary()) {
                highestSalaryEmployee = employees[i];
            }
        }

        return highestSalaryEmployee;
    }

    public Employee getById(String employeeID)
            throws EmployeeNotFoundException {

        for (int i = 0; i < size; i++) {
            if (employees[i].getEmployeeID().equals(employeeID)) {
                return employees[i];
            }
        }

        throw new EmployeeNotFoundException(
                "Employee with ID " + employeeID + " not found."
        );
    }

    public boolean hasEmployeesByStatus(EmployeeStatus status) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getStatus() == status) {
                return true;
            }
        }
        return false;
    }

    public void printByStatus(EmployeeStatus status) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getStatus() == status) {
                System.out.println(
                        employees[i].getEmployeeID() + " - "
                                + employees[i].getName() + " "
                                + employees[i].getSurname()
                );
            }
        }
    }

    public boolean hasEmployeesByDepartment(Department department) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getDepartment() == department) {
                return true;
            }
        }
        return false;
    }

    public void printByDepartment(Department department) {
        for (int i = 0; i < size; i++) {
            if (employees[i].getDepartment() == department) {
                System.out.println(
                        employees[i].getEmployeeID() + " - "
                                + employees[i].getName() + " "
                                + employees[i].getSurname()
                );
            }
        }
    }
}