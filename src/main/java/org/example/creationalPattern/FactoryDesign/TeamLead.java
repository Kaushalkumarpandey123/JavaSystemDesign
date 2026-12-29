package org.example.creationalPattern.FactoryDesign;

public class TeamLead extends Employee {

    private String awards;
    private int price;
    private String designation;

    public TeamLead(EmployeeType type){
        super(type);
    }

    public TeamLead(Employee employee) {
        super(employee.getType());
        super.setName(employee.getName());
        super.setEmail(employee.getEmail());
        super.setDepartment(employee.getDepartment());
        super.setManager(employee.getManager());
        super.setCompanyName(employee.getCompanyName());
        super.setAddress(employee.getAddress());
    }

    public TeamLead(TeamLead teamLead) {
        super(teamLead.getType());
        this.awards = teamLead.getAwards();
        this.price = teamLead.getPrice();
        this.designation = teamLead.getDesignation();
        super.setName(teamLead.getName());
        super.setEmail(teamLead.getEmail());
        super.setDepartment(teamLead.getDepartment());
        super.setManager(teamLead.getManager());
        super.setCompanyName(teamLead.getCompanyName());
        super.setAddress(teamLead.getAddress());
    }

    public String getAwards() {
        return awards;
    }

    public void setAwards(String awards) {
        this.awards = awards;
    }

    public int getPrice() {
        return price;
    }

    public void setPrice(int price) {
        this.price = price;
    }

    public String getDesignation() {
        return designation;
    }

    public void setDesignation(String designation) {
        this.designation = designation;
    }

    @Override
    public String toString() {
        return "TeamLead{" +
                "name='" + super.getName() + '\'' +
                ", type='" + super.getType() + '\'' +
                ", email='" + super.getEmail() + '\'' +
                ", designation='" + designation + '\'' +
                ", awards='" + awards + '\'' +
                ", price=" + price +
                ", address='" + super.getAddress() + '\'' +
                ", manager='" + super.getManager() + '\'' +
                ", department='" + super.getDepartment() + '\'' +
                ", companyName='" + super.getCompanyName() + '\'' +
                '}';
    }

}