package homeworks.employee;

import java.util.Scanner;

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
            System.out.println("Please input 6 for DELETE EMPLOYEE BY ID");
            System.out.println("Please input 7 for SEARCH COMPANY BY ID");
            System.out.println("Please input 8 for PRINT EMPLOYEES BY COMPANY ID");
            System.out.println("Please input 9 for CHANGE EMPLOYEE COMPANY");
            System.out.println("Please input 10 for PRINT EMPLOYEE COMPANY");
            System.out.println("Please input 11 for COUNT EMPLOYEES BY COMPANY ID");
            System.out.println("Please input 12 for CALCULATE TOTAL SALARY BY COMPANY ID");
            System.out.println("Please input 13 for FIND EMPLOYEE WITH HIGHEST SALARY");
            System.out.println("Please input 14 for DELETE COMPANY BY ID");
            System.out.println("Please input 15 for PRINT ALL COMPANIES");

            if (!scanner.hasNextInt()) {
                System.out.println("Invalid input. Please input a number.");
                scanner.nextLine();
                continue;
            }
            int command = scanner.nextInt();
            scanner.nextLine();

            switch (command) {

                case 0:
                    System.out.println("Program finished.");
                    return;

                case 1:
                    System.out.println("Please input employee name:");
                    String name = scanner.nextLine();

                    System.out.println("Please input employee surname:");
                    String surname = scanner.nextLine();

                    System.out.println("Please input employee ID:");
                    String employeeID = scanner.nextLine();

                    System.out.println("Please input employee salary:");
                    int employeeSalary = scanner.nextInt();
                    scanner.nextLine();

                    System.out.println("Please input employee company ID:");
                    String companyId = scanner.nextLine();

                    Company company = companyStorage.getById(companyId);

                    if (company == null) {
                        System.out.println("Company with ID " + companyId + " not found.");
                        System.out.println("Please add the company first.");
                        break;
                    }

                    System.out.println("Please input employee position:");
                    String employeePosition = scanner.nextLine();

                    Employee employee = new Employee(
                            name,
                            surname,
                            employeeID,
                            employeeSalary,
                            company,
                            employeePosition
                    );
                    boolean added = storage.add(employee);

                    if (added) {
                        System.out.println("Employee successfully added!");
                    }
                    break;

                case 2:
                    storage.printAll();
                    break;

                case 3:
                    System.out.println("Please input employee ID:");
                    String id = scanner.nextLine();

                    Employee foundEmployee = storage.searchById(id);

                    if (foundEmployee != null) {
                        System.out.println(foundEmployee);
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;

                case 4: {
                    System.out.println("Please input employee company:");
                    String companyName = scanner.nextLine();

                    storage.searchByCompany(companyName);
                    break;
                }


                case 5: {
                    System.out.println("Please input company ID:");
                    companyId = scanner.nextLine();

                    System.out.println("Please input company name:");
                    String companyName = scanner.nextLine();

                    System.out.println("Please input company industry:");
                    String industry = scanner.nextLine();

                    System.out.println("Please input company country:");
                    String country = scanner.nextLine();

                    company = new Company(companyId, companyName, industry, country);

                    companyStorage.add(company);
                    break;
                }


                case 6:
                    System.out.println("Please input employee ID:");
                    String employeeDelete = scanner.nextLine();

                    storage.deleteById(employeeDelete);
                    break;

                default:
                    System.out.println("Invalid command. Please try again.");
                    break;

                case 7: {
                    System.out.println("Please input company ID:");
                    String ID = scanner.nextLine();

                    Company foundCompany = companyStorage.getById(ID);

                    if (foundCompany != null) {
                        System.out.println(foundCompany);
                    } else {
                        System.out.println("Company not found.");
                    }
                    break;
                }

                case 8: {
                    System.out.println("Please input company Id:");
                    companyId = scanner.nextLine();

                    storage.printByCompanyId(companyId);
                    break;
                }

                case 9: {
                    System.out.println("Please input employee ID:");
                    employeeID = scanner.nextLine();

                    foundEmployee = storage.searchById(employeeID);

                    if (foundEmployee != null) {
                        System.out.println("Please input new company ID:");
                        String newCompanyId = scanner.nextLine();

                        Company newCompany = companyStorage.getById(newCompanyId);

                        if (newCompany != null) {
                            foundEmployee.setCompany(newCompany);
                            System.out.println("Employee company successfully changed!");
                        } else {
                            System.out.println("Company not found.");
                        }

                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                }

                case 10: {
                    System.out.println("Please input employee ID:");
                    employeeID = scanner.nextLine();

                    foundEmployee = storage.searchById(employeeID);

                    if (foundEmployee != null) {
                        System.out.println(foundEmployee.getCompany());
                    } else {
                        System.out.println("Employee not found.");
                    }
                    break;
                }

                case 11: {
                    System.out.println("Please input company ID:");
                    companyId = scanner.nextLine();

                    int count = storage.countEmployeesByCompanyId(companyId);
                    company = companyStorage.getById(companyId);

                    if (company != null) {
                        System.out.println("Company: " + company.getName());
                        System.out.println("Employees count: " + count);
                    } else {
                        System.out.println("Company not found.");
                    }
                    break;
                }

                case 12: {
                    System.out.println("Please input company ID:");
                    companyId = scanner.nextLine();

                    int totalSalary = storage.calculateTotalSalaryByCompanyId(companyId);
                    company = companyStorage.getById(companyId);

                    if (company != null) {
                        System.out.println("Company: " + company.getName());
                        System.out.println("Total salary: " + totalSalary);
                    } else {
                        System.out.println("Company not found.");
                    }
                    break;
                }

                case 13: {
                    Employee highestSalaryEmployee = storage.findEmployeeWithHighestSalary();

                    if (highestSalaryEmployee != null) {
                        System.out.println("Employee with highest salary:");
                        System.out.println(highestSalaryEmployee);
                    } else {
                        System.out.println("No employees found.");
                    }

                    break;
                }

                case 14: {
                    System.out.println("Please input company ID:");
                    companyId = scanner.nextLine();

                    company = companyStorage.getById(companyId);

                    if (company == null) {
                        System.out.println("Company not found.");
                    } else {
                        int count = storage.countEmployeesByCompanyId(companyId);

                        if (count > 0) {
                            System.out.println("Cannot delete company.");
                            System.out.println("Company has " + count + " employees.");
                        } else {
                            companyStorage.deleteById(companyId);
                            System.out.println("Company successfully deleted.");
                        }
                    }

                    break;
                }

                case 15: {companyStorage.printAll();
                    break;
                }
            }
        }
    }
}
