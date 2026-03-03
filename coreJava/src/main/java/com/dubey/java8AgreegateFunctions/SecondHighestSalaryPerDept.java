package com.dubey.java8AgreegateFunctions;

import java.util.*;
import java.util.stream.Collectors;

public class SecondHighestSalaryPerDept {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
            new Employee("Alice", "IT", 70000),
            new Employee("Bob", "IT", 80000),
            new Employee("Charlie", "IT", 60000),
            new Employee("David", "HR", 50000),
            new Employee("Eve", "HR", 55000),
            new Employee("Frank", "HR", 45000),
            new Employee("Grace", "Finance", 75000),
            new Employee("Helen", "Finance", 72000)
        );

        Map<String, Optional<Employee>> secondHighestByDept =
            employees.stream()
                     .collect(Collectors.groupingBy(
                         Employee::getDepartment,
                         Collectors.collectingAndThen(
                             Collectors.toList(),
                             list -> list.stream()
                                         .sorted(Comparator.comparingDouble(Employee::getSalary).reversed())
                                         .skip(1) // skip the highest
                                         .findFirst() // get 2nd highest
                         )
                     ));

        secondHighestByDept.forEach((dept, emp) ->
            System.out.println(dept + " -> " +
                (emp.isPresent() ? emp.get() : "No 2nd highest salary"))
        );
    }
}
