package com.example.demoApplication.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

@Entity
public class Employee {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String firstName;
    private String lastName;
    private int age;
    private double salary;
    private String education;

    // Construtor vazio obrigatório para o JPA
    public Employee() {
    }
    public Employee(String firstName, String lastName, int age, double salary, String education) {
        this.firstName = firstName;
        this.lastName = lastName;
        this.age = age;
        this.salary = salary;
        this.education = education;
    }

    // --- Getters e Setters ---
    // (Na aula, se o professor usar o Lombok, você pode usar @Data, mas aqui estão os métodos padrão)
    
    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }

    public String getFirstName() { return firstName; }
    public void setFirstName(String firstName) { this.firstName = firstName; }

    public String getLastName() { return lastName; }
    public void setLastName(String lastName) { this.lastName = lastName; }

    public int getAge() { return age; }
    public void setAge(int age) { this.age = age; }

    public double getSalary() { return salary; }
    public void setSalary(double salary) { this.salary = salary; }

    public String getEducation() { return education; }
    public void setEducation(String education) { this.education = education; }
}