package org.example.creationalPattern.FactoryDesign;

public class EmployeeFactory {

    public Employee getEmployee(EmployeeType type) throws Exception {
        switch (type) {
            case NORMAL -> {
                NormalEmployee normalEmployee = new NormalEmployee(type);
                normalEmployee.setCompanyName("Newgen");
                normalEmployee.setDepartment("Trade");
                normalEmployee.setAddress("Noida B-19");
                return normalEmployee;
            }
            case TEAM_LEADER -> {
                TeamLead teamLead = new TeamLead(type);
                teamLead.setCompanyName("Newgen");
                teamLead.setDepartment("Trade");
                teamLead.setAddress("Noida B-19");
                teamLead.setDesignation("TL");
                return teamLead;
            }
            default -> throw new Exception("Unknown Employee Type");
        }
    }
}
