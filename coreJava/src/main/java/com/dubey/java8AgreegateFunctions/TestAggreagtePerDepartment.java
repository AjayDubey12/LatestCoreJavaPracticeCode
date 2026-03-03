package com.dubey.java8AgreegateFunctions;

import java.util.Arrays;
import java.util.DoubleSummaryStatistics;
import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class TestAggreagtePerDepartment {
    public static void main(String[] args) {
        List<Employee> employees = Arrays.asList(
                new Employee("Alice", "IT", 50000),
                new Employee("Bob", "HR", 40000),
                new Employee("Charlie", "IT", 60000),
                new Employee("David", "Finance", 45000)
        );
       // Problem 7: Count Employees with Salary > 50k per Department

        Map<String, Long> highSalaryCountByDept = employees.stream()
                .filter(e -> e.getSalary() > 50000)
                .collect(Collectors.groupingBy(Employee::getDepartment, Collectors.counting()));

        highSalaryCountByDept.forEach((dept, count) -> System.out.println(dept + ": " + count));


        //Problem 8: Summary Statistics per Department
        Map<String, DoubleSummaryStatistics> statsByDept = employees.stream()
                .collect(Collectors.groupingBy(Employee::getDepartment,
                        Collectors.summarizingDouble(Employee::getSalary)));

        statsByDept.forEach((dept, stats) -> {
            System.out.println(dept + " -> Count: " + stats.getCount() +
                    ", Sum: " + stats.getSum() +
                    ", Min: " + stats.getMin() +
                    ", Max: " + stats.getMax() +
                    ", Avg: " + stats.getAverage());
        });
    }
}
