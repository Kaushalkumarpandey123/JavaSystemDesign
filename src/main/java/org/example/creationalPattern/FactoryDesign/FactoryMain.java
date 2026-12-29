package org.example.creationalPattern.FactoryDesign;

/*
    Factory is responsible for creating objects and deciding which concrete class
    object should be instantiated based on the given input or requirement.
*/

public class FactoryMain {

    public static void main(String[] args) throws Exception {

        EmployeeFactory factory = new EmployeeFactory();

        Employee employee1 = factory.getEmployee(EmployeeType.NORMAL);
        employee1.setName("Kaushal");
        employee1.setEmail("kaushal.pandey@newgensoft.com");
        System.out.println(employee1);

        TeamLead teamLead1 = (TeamLead) factory.getEmployee(EmployeeType.TEAM_LEADER);
        teamLead1.setName("Archit");
        teamLead1.setAwards("Rising");
        System.out.println(teamLead1);


    }

}
