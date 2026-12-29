package org.example.creationalPattern.FactoryDesign;

public class NormalEmployee extends Employee {

    private String awards;
    private int price;

    public NormalEmployee(EmployeeType type) {
        super(type);
    }

    public NormalEmployee(Employee employee) {
        super(employee.getType());
        super.setName(employee.getName());
        super.setEmail(employee.getEmail());
        super.setDepartment(employee.getDepartment());
        super.setManager(employee.getManager());
        super.setCompanyName(employee.getCompanyName());
        super.setAddress(employee.getAddress());
    }

    public NormalEmployee(NormalEmployee normalEmployee) {
        super(normalEmployee.getType());
        this.awards = normalEmployee.getAwards();
        this.price = normalEmployee.getPrice();
        super.setName(normalEmployee.getName());
        super.setEmail(normalEmployee.getEmail());
        super.setDepartment(normalEmployee.getDepartment());
        super.setManager(normalEmployee.getManager());
        super.setCompanyName(normalEmployee.getCompanyName());
        super.setAddress(normalEmployee.getAddress());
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

    @Override
    public String toString() {
        return "NormalEmployee{" +
                "name='" + super.getName() + '\'' +
                ", type='" + super.getType() + '\'' +
                ", email='" + super.getEmail() + '\'' +
                ", awards='" + awards + '\'' +
                ", price=" + price +
                ", address='" + super.getAddress() + '\'' +
                ", manager='" + super.getManager() + '\'' +
                ", department='" + super.getDepartment() + '\'' +
                ", companyName='" + super.getCompanyName() + '\'' +
                '}';
    }

}
