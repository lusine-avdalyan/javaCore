package homeworks.employee;

import java.util.Objects;
import homeworks.employee.exception.InvalidSalaryException;
import homeworks.employee.exception.EmployeeAlreadyFiredException;

public class Employee {

    private String name;
    private String surname;
    private String employeeID;
    private int salary;
    private Company company;
    private String position;
    private EmployeeStatus status;
    private Department department;


    public Employee(String name, String surname, String employeeID,
                    int salary, Company company, String position, Department department) {

        this.name = name;
        this.surname = surname;
        this.employeeID = employeeID;
        setSalary(salary);
        this.company = company;
        this.position = position;
        this.status = EmployeeStatus.ACTIVE;
        this.department = department;
    }


    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public String getEmployeeID() {
        return employeeID;
    }

    public int getSalary() {
        return salary;
    }

    public Company getCompany() {
        return company;
    }

    public String getPosition() {
        return position;
    }

    public EmployeeStatus getStatus() {
        return status;
    }

    public Department getDepartment() {
        return department;
    }


    public void setName(String name) {
        this.name = name;
    }

    public void setSurname(String surname) {
        this.surname = surname;
    }

    public void setEmployeeID(String employeeID) {
        this.employeeID = employeeID;
    }

    public void setSalary(int salary) {

        if (salary <= 0) {
            throw new InvalidSalaryException(
                    "Error: Salary must be greater than 0."
            );
        }

        if (salary > MAX_SALARY) {
            throw new InvalidSalaryException(
                    "Error: Salary cannot exceed 10000000."
            );
        }

        this.salary = salary;
    }

    public void setCompany(Company company) {
        this.company = company;
    }

    public void setPosition(String position) {
        this.position = position;
    }

    public void setStatus(EmployeeStatus status)
            throws EmployeeAlreadyFiredException {

        if (this.status == EmployeeStatus.FIRED
                && status == EmployeeStatus.FIRED) {

            throw new EmployeeAlreadyFiredException(
                    "Error: Employee " + employeeID + " is already fired."
            );
        }

        this.status = status;
    }
    public void setDepartment(Department department) {
        this.department = department;
    }

    @Override
    public String toString() {
        return "Employee{" +
                "name=" + name +
                ", surname=" + surname +
                ", employeeID=" + employeeID +
                ", salary=" + salary +
                ", company=" + company +
                ", position=" + position +
                ", status=" + status +
                ", department=" + department +
                '}';
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Employee employee = (Employee) obj;

        return Objects.equals(employeeID, employee.employeeID);
    }

    @Override
    public int hashCode() {
        return Objects.hash(employeeID);
    }

}
