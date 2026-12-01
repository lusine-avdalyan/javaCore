package homeworks.employee;

import homeworks.employee.exception.CompanyNotFoundException;

public class CompanyStorage {

    private Company[] companies = new Company[10];
    private int size = 0;

    public void add(Company company) {

        if (company == null) {
            return;
        }

        for (int i = 0; i < size; i++) {
            if (companies[i].equals(company)) {
                return;
            }
        }

        if (size == companies.length) {

            Company[] newCompanies =
                    new Company[companies.length * 2];

            for (int i = 0; i < size; i++) {
                newCompanies[i] = companies[i];
            }

            companies = newCompanies;
        }

        companies[size] = company;
        size++;
    }

    public void printAll() {

        if (size == 0) {
            System.out.println("No companies found.");
            return;
        }

        for (int i = 0; i < size; i++) {
            System.out.println(companies[i]);
        }
    }

    public Company getById(String id) {
        for (int i = 0; i < size; i++) {
            if (companies[i].getCompanyId().equals(id)) {
                return companies[i];
            }
        }

        return null;
    }

    public Company getByName(String name) {

        for (int i = 0; i < size; i++) {

            if (companies[i].getName().equals(name)) {
                return companies[i];
            }
        }

        return null;
    }

    public boolean deleteById(String companyId) {
        Company company = getById(companyId);

        if (company == null) {
            return false;
        }

        for (int i = 0; i < size; i++) {
            if (companies[i].getCompanyId().equals(companyId)) {

                for (int j = i; j < size - 1; j++) {
                    companies[j] = companies[j + 1];
                }

                companies[size - 1] = null;
                size--;

                return true;
            }
        }

        return false;
    }

    public Company findById(String id)
            throws CompanyNotFoundException {

        for (int i = 0; i < size; i++) {
            if (companies[i].getCompanyId().equals(id)) {
                return companies[i];
            }
        }

        throw new CompanyNotFoundException(
                "Company with ID " + id + " not found."
        );
    }
}

