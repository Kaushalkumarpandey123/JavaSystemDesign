package org.example.annotation;

@Component
public class Employee {
    private String name;
    private String email;
    @JsonIgnore
    private String password;
    private Address address;
}
