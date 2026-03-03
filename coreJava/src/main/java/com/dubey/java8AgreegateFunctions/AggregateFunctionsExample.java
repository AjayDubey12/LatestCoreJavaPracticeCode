package com.dubey.java8AgreegateFunctions;

import java.util.*;
import java.util.stream.*;

public class AggregateFunctionsExample {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "IT", 50000),
            new Employee("Bob", "HR", 40000),
            new Employee("Charlie", "IT", 60000),
            new Employee("David", "Finance", 45000)
        );

        // Total Salary
        double totalSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .sum();

        // Average Salary
        double averageSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .average()
                .orElse(0);

        // Maximum Salary
        double maxSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .max()
                .orElse(0);

        // Minimum Salary
        double minSalary = employees.stream()
                .mapToDouble(Employee::getSalary)
                .min()
                .orElse(0);

        // Count employees in IT department
        long itCount = employees.stream()
                .filter(e -> e.getDepartment().equalsIgnoreCase("IT"))
                .count();

        System.out.println("Total Salary: " + totalSalary);
        System.out.println("Average Salary: " + averageSalary);
        System.out.println("Maximum Salary: " + maxSalary);
        System.out.println("Minimum Salary: " + minSalary);
        System.out.println("Number of employees in IT: " + itCount);

//Problem 1: Count Employees per Department

        Map<String, Long> countByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        countByDept.forEach((dept, count) -> System.out.println(dept + ": " + count));

        //Problem 2: Maximum Salary per Department

        Map<String, Optional<Employee>> maxSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary))));

        maxSalaryByDept.forEach((dept, emp) ->
                System.out.println(dept + ": " + emp.map(Employee::getName).orElse("None")));

//Problem 3: Minimum Salary per Department
        Map<String, Optional<Employee>> minSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.minBy(Comparator.comparingDouble(Employee::getSalary))));

        minSalaryByDept.forEach((dept, emp) ->
                System.out.println(dept + ": " + emp.map(Employee::getName).orElse("None")));


        //Problem 4: Total Salary per Department
        Map<String, Double> totalSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.summingDouble(Employee::getSalary)));

        totalSalaryByDept.forEach((dept, sum) -> System.out.println(dept + ": " + sum));


        //Problem 5: Average Salary per Department

        Map<String, Double> avgSalaryByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.averagingDouble(Employee::getSalary)));

        avgSalaryByDept.forEach((dept, avg) -> System.out.println(dept + ": " + avg));




    }
}
