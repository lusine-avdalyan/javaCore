package homeworks.employee;

import java.util.Objects;

public class Company {

    private String companyId;
    private String name;
    private String industry;
    private String country;

    public Company() {
    }

    public Company(String companyId, String name, String industry, String country) {
        this.companyId = companyId;
        this.name = name;
        this.industry = industry;
        this.country = country;
    }

    public String getCompanyId() {
        return companyId;
    }

    public String getName() { return name; }

    public String getIndustry() {
        return industry;
    }

    public String getCountry() {
        return country;
    }


    public void setCompanyId(String companyId) {
        this.companyId = companyId;
    }

    public void setName(String name) {
        this.name = name;
    }

    public void setIndustry(String industry) {
        this.industry = industry;
    }

    public void setCountry(String country) {
        this.country = country;
    }

    @Override
    public String toString() {
        return "CompanyId: " + companyId
                + ", Name: " + name
                + ", Industry: " + industry
                + ", Country: " + country;
    }

    @Override
    public boolean equals(Object obj) {
        if (this == obj) {
            return true;
        }

        if (obj == null || getClass() != obj.getClass()) {
            return false;
        }

        Company company = (Company) obj;

        return Objects.equals(this.companyId, company.companyId);
    }

    @Override
    public int hashCode() {
        return Objects.hash(companyId);
    }
}
