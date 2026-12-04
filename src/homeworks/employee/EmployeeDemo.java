package homeworks.employee;

import java.util.Scanner;

import homeworks.employee.exception.EmployeeNotFoundException;
import homeworks.employee.exception.CompanyNotFoundException;
import homeworks.employee.exception.DuplicateEmployeeException;
import homeworks.employee.exception.InvalidSalaryException;
import homeworks.employee.exception.EmployeeAlreadyFiredException;

public class EmployeeDemo {

    public static void main(String[] args) {

        EmployeeStorage storage = new EmployeeStorage();
        CompanyStorage companyStorage = new CompanyStorage();

        Scanner scanner = new Scanner(System.in);

        while (true) {

            System.out.println("Please input 0 for EXIT");
            System.out.println("Please input 1 for ADD EMPLOYEE");
            System.out.println("Please input 2 for PRINT ALL EMPLOYEES");
            System.out.println("Please input 3 for SEARCH EMPLOYEE BY ID");
            System.out.println("Please input 4 for SEARCH EMPLOYEES BY COMPANY NAME");
            System.out.println("Please input 5 for ADD COMPANY");
            System.out.println("Please input 6 for PRINT ALL COMPANIES");
            System.out.println("Please input 7 for SEARCH COMPANY BY ID");
            System.out.println("Please input 8 for PRINT EMPLOYEES BY COMPANY ID");
            System.out.println("Please input 9 for CHANGE EMPLOYEE COMPANY");
            System.out.println("Please input 10 for PRINT EMPLOYEE COMPANY");
            System.out.println("Please input 11 for CHANGE EMPLOYEE STATUS");
            System.out.println("Please input 12 for PRINT EMPLOYEES BY STATUS");
            System.out.println("Please input 13 for PRINT EMPLOYEES BY DEPARTMENT");
            System.out.println("Please input 14 for CHANGE EMPLOYEE SALARY");
            System.out.println("Please input 15 for PRINT AVAILABLE STATUSES");
            System.out.println("Please input 16 for PRINT AVAILABLE DEPARTMENTS");
            System.out.println("Please input 17 for DELETE EMPLOYEE BY ID");
            System.out.println("Please input 18 for COUNT EMPLOYEES BY COMPANY ID");
            System.out.println("Please input 19 for CALCULATE TOTAL SALARY BY COMPANY ID");
            System.out.println("Please input 20 for FIND EMPLOYEE WITH HIGHEST SALARY");
            System.out.println("Please input 21 for DELETE COMPANY BY ID");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please input a number.");
                scanner.nextLine();
                continue;
            }

            int command = scanner.nextInt();
            scanner.nextLine();

            switch (command) {

                case 0: {
                    System.out.println("Program finished.");
                    return;
                }

                case 1: {
                    System.out.println("Please input employee name:");
                    String name = scanner.nextLine();

                    System.out.println("Please input employee surname:");
                    String surname = scanner.nextLine();

                    System.out.println("Please input employee ID:");
                    String employeeID = scanner.nextLine();

                    System.out.println("Please input employee salary:");

                    int employeeSalary;

                    try {
                        employeeSalary = Integer.parseInt(scanner.nextLine());

                    } catch (NumberFormatException e) {
                        System.out.println("Invalid salary. Please enter a number.");
                        break;
                    }

                    System.out.println("Please input employee company ID:");
                    String companyId = scanner.nextLine();

                    Company company;

                    try {
                        company = companyStorage.findById(companyId);
                    } catch (CompanyNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                        System.out.println("Please add the company first.");
                        break;
                    }

                    System.out.println("Please input employee position:");
                    String employeePosition = scanner.nextLine();

                    System.out.println("Please input employee department:");
                    String departmentInput = scanner.nextLine();

                    try {
                        Department department = Department.valueOf(departmentInput);

                        Employee employee = new Employee(
                                name, surname, employeeID,
                                employeeSalary, company, employeePosition, department
                        );

                        storage.add(employee);

                        System.out.println("Employee successfully added!");

                    } catch (InvalidSalaryException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (DuplicateEmployeeException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid department!");
                    }

                    break;
                }

                case 2: {
                    storage.printAll();
                    break;
                }

                case 3: {
                    System.out.println("Please input employee ID:");
                    String id = scanner.nextLine();

                    try {
                        Employee foundEmployee = storage.getById(id);
                        System.out.println(foundEmployee);

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    } finally {
                        System.out.println("Operation finished.");
                    }

                    break;
                }

                case 4: {
                    System.out.println("Please input employee company:");
                    String companyName = scanner.nextLine();

                    storage.searchByCompany(companyName);
                    break;
                }

                case 5: {
                    System.out.println("Please input company ID:");
                    String companyId = scanner.nextLine();

                    System.out.println("Please input company name:");
                    String companyName = scanner.nextLine();

                    System.out.println("Please input company industry:");
                    String industry = scanner.nextLine();

                    System.out.println("Please input company country:");
                    String country = scanner.nextLine();

                    Company company = new Company(
                            companyId,
                            companyName,
                            industry,
                            country
                    );

                    companyStorage.add(company);
                    break;
                }

                case 6: {
                    companyStorage.printAll();
                    break;
                }

                case 7: {
                    System.out.println("Please input company ID:");
                    String ID = scanner.nextLine();

                    try {
                        Company foundCompany = companyStorage.findById(ID);
                        System.out.println(foundCompany);

                    } catch (CompanyNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;
                }

                case 8: {
                    System.out.println("Please input company ID:");
                    String companyId = scanner.nextLine();

                    storage.printByCompanyId(companyId);
                    break;
                }

                case 9: {
                    System.out.println("Please input employee ID:");
                    String employeeID = scanner.nextLine();

                    try {
                        Employee foundEmployee = storage.getById(employeeID);

                        System.out.println("Please input new company ID:");
                        String newCompanyId = scanner.nextLine();

                        Company newCompany = companyStorage.findById(newCompanyId);

                        foundEmployee.setCompany(newCompany);

                        System.out.println("Employee company successfully changed!");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (CompanyNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;
                }

                case 10: {
                    System.out.println("Please input employee ID:");
                    String employeeID = scanner.nextLine();

                    try {
                        Employee foundEmployee = storage.getById(employeeID);

                        System.out.println(foundEmployee.getCompany());

                    } catch (EmployeeNotFoundException e) {
                        System.out.println("Error: " + e.getMessage());
                    }

                    break;
                }

                case 11: {
                    System.out.println("Enter employee ID:");
                    String employeeID = scanner.nextLine();

                    try {
                        Employee foundEmployee = storage.getById(employeeID);

                        System.out.println("Current status: "
                                + foundEmployee.getStatus());

                        System.out.println("Enter new status:");
                        String statusInput = scanner.nextLine();

                        EmployeeStatus newStatus =
                                EmployeeStatus.valueOf(statusInput);

                        foundEmployee.setStatus(newStatus);

                        System.out.println("Employee status successfully updated.");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println(e.getMessage());

                    } catch (EmployeeAlreadyFiredException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Invalid status. Please enter a valid status."
                        );
                    }

                    break;
                }

                case 12: {
                    System.out.println("Enter status:");
                    String statusInput = scanner.nextLine();

                    try {
                        EmployeeStatus status =
                                EmployeeStatus.valueOf(statusInput);

                        if (storage.hasEmployeesByStatus(status)) {
                            System.out.println("Employees with status " + status + ":");
                            storage.printByStatus(status);
                        } else {
                            System.out.println(
                                    "No employees found with status " + status + "."
                            );
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println("Invalid status. Please enter a valid status.");
                    }

                    break;
                }

                case 13: {
                    System.out.println("Enter department:");
                    String departmentInput = scanner.nextLine();

                    try {
                        Department department =
                                Department.valueOf(departmentInput);

                        if (storage.hasEmployeesByDepartment(department)) {
                            System.out.println("Employees in " + department + ":");
                            storage.printByDepartment(department);
                        } else {
                            System.out.println(
                                    "No employees found in department " + department + "."
                            );
                        }

                    } catch (IllegalArgumentException e) {
                        System.out.println(
                                "Invalid department. Please enter a valid department."
                        );
                    }

                    break;
                }

                case 14: {
                    System.out.println("Enter employee ID:");
                    String employeeID = scanner.nextLine();

                    try {
                        Employee foundEmployee = storage.getById(employeeID);

                        System.out.println("Current salary: "
                                + foundEmployee.getSalary());

                        System.out.println("Enter new salary:");
                        int newSalary = Integer.parseInt(scanner.nextLine());

                        foundEmployee.setSalary(newSalary);

                        System.out.println("Salary successfully updated.");

                    } catch (EmployeeNotFoundException e) {
                        System.out.println(e.getMessage());

                    } catch (InvalidSalaryException e) {
                        System.out.println("Error: " + e.getMessage());

                    } catch (NumberFormatException e) {
                        System.out.println("Please enter a valid number.");
                    }

                    break;
                }

                case 15: {
                    System.out.println("Available statuses:");

                    for (EmployeeStatus status : EmployeeStatus.values()) {
                        System.out.println(status);
                    }

                    break;
                }

                case 16: {
                    System.out.println("Available departments:");

                    for (Department department : Department.values()) {
                        System.out.println(department);
                    }

                    break;
                }

                case 17: {
                    System.out.println("Please input employee ID:");
                    String employeeDelete = scanner.nextLine();

                    storage.deleteById(employeeDelete);
                    break;
                }

                case 18: {
                    System.out.println("Please input company ID:");
                    String companyId = scanner.nextLine();

                    int count = storage.countEmployeesByCompanyId(companyId);
                    Company company = companyStorage.getById(companyId);

                    if (company != null) {
                        System.out.println("Company: " + company.getName());
                        System.out.println("Employees count: " + count);

                    } else {
                        System.out.println("Company not found.");
                    }

                    break;
                }

                case 19: {
                    System.out.println("Please input company ID:");
                    String companyId = scanner.nextLine();

                    int totalSalary =
                            storage.calculateTotalSalaryByCompanyId(companyId);

                    Company company = companyStorage.getById(companyId);

                    if (company != null) {
                        System.out.println("Company: " + company.getName());
                        System.out.println("Total salary: " + totalSalary);

                    } else {
                        System.out.println("Company not found.");
                    }

                    break;
                }

                case 20: {
                    Employee highestSalaryEmployee =
                            storage.findEmployeeWithHighestSalary();

                    if (highestSalaryEmployee != null) {
                        System.out.println("Employee with highest salary:");
                        System.out.println(highestSalaryEmployee);

                    } else {
                        System.out.println("No employees found.");
                    }

                    break;
                }

                case 21: {
                    System.out.println("Please input company ID:");
                    String companyId = scanner.nextLine();

                    Company company = companyStorage.getById(companyId);

                    if (company == null) {
                        System.out.println("Company not found.");

                    } else {
                        int count =
                                storage.countEmployeesByCompanyId(companyId);

                        if (count > 0) {
                            System.out.println("Cannot delete company.");
                            System.out.println(
                                    "Company has " + count + " employees."
                            );

                        } else {
                            companyStorage.deleteById(companyId);
                            System.out.println("Company successfully deleted.");
                        }
                    }

                    break;
                }

                default: {
                    System.out.println("Invalid command. Please try again.");
                    break;
                }
            }
        }
    }
}