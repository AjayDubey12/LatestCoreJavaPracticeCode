package com.dubey.stream;

import lombok.*;

import java.util.*;
import java.util.stream.Collectors;

/**
 * sql query to find highest sal from each department emp have deptId as mapping
 * Approach-1
 * join both table based deptId  and select required column data and then select max salary with subquery as
 select e.id,e.name,e.salary as maxSal,d.deptName from Employee e inner join department d
  on e.deptId=d.deptId
  where e.salary =(select max(salary) from employee where deptId=e.deptId)
 *
 * Approach-2
 * use window function as rank() or rowNumber()
 *
 select d.deptName,e.name,e.sal from (select *, Rank() over partition By deptId order by salary desc) as rnk from employee ) e
 JOIN department d on e.deptiId=d.deptId
 where e.rnk=1
 */
public class FindHighestEmpSalaryFromEachDepartment {
 public static void main(String[] args) {
  Department d1= Department.builder().deptId(100L).deptName("HR").build();
  Department d2= Department.builder().deptId(101L).deptName("IT").build();
  Department d3= Department.builder().deptId(102L).deptName("FINANCE").build();

  Employee e1 =Employee.builder().id(1L).name("AJ").salary(20000.0).department(d1).build();
  Employee e2 =Employee.builder().id(2L).name("ALEX").salary(40000.0).department(d1).build();

  Employee e3 =Employee.builder().id(3L).name("JD").salary(20000.0).department(d2).build();

  Employee e4 =Employee.builder().id(4L).name("RJ").salary(50000.0).department(d2).build();

  Employee e5 =Employee.builder().id(5L).name("DJ").salary(60000.0).department(d3).build();

  Employee e6 =Employee.builder().id(6L).name("JJ").salary(40000.0).department(d3).build();

 List<Employee> empList=Arrays.asList(e1,e2,e3,e4,e5,e6);

 getHighestSalFromEachDepartment(empList).entrySet().stream().forEach((entry)-> System.out.println( "Employee with Highest salary "+entry.getValue()+" in dept"+entry.getKey()));
//
  getHighestSalFromEachDepartment(empList).entrySet().stream().forEach((entry)-> System.out.println( entry.getKey()+" Department with Highest emp Salary->"+entry.getValue().getSalary()));

 }

 static Map<String,Employee> getHighestSalFromEachDepartment(List<Employee>empList){
  Map<String,Employee> deptHighSal=empList.stream().collect(Collectors.groupingBy(emp->emp.getDepartment().getDeptName(),LinkedHashMap::new, Collectors.collectingAndThen(Collectors.maxBy(Comparator.comparingDouble(Employee::getSalary)), Optional::get)));
  return  deptHighSal;
 }

}


@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
 class Employee{
 private Long id;
 private String name;
 private double salary;
 private Department department;


}

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
class Department{
 private Long deptId;
 private String deptName;

}