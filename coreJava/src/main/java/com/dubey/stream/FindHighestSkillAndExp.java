package com.dubey.stream;

import lombok.*;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Set;
import java.util.stream.Collectors;

public class FindHighestSkillAndExp {

    public static void main(String[] args) {
        EmployeeWithExp e1 = EmployeeWithExp.builder().id(100L).name("AJ").experience(10).skills(Arrays.asList("java", "db", "ui")).build();
        EmployeeWithExp e2 = EmployeeWithExp.builder().id(101L).name("JJ").experience(12).skills(Arrays.asList("java", "db","ui", "XX", "YY")).build();

        EmployeeWithExp e3 = EmployeeWithExp.builder().id(102L).name("BB").experience(12).skills(Arrays.asList("java", "ui")).build();

        EmployeeWithExp e4 = EmployeeWithExp.builder().id(103L).name("CC").experience(7).skills(Arrays.asList("java")).build();
        EmployeeWithExp e5 = EmployeeWithExp.builder().id(104L).name("EE").experience(8).skills(Arrays.asList("java", "db", "ui", "mongo")).build();
        EmployeeWithExp e6 = EmployeeWithExp.builder().id(105L).name("DD").experience(4).skills(Arrays.asList("java", "db", "ui", "XX", "YY")).build();

        List<EmployeeWithExp> list = Arrays.asList(e1, e2, e3, e4, e5, e6);


        //sort employee with  experience fi same experience then sort based on skills.
       List<EmployeeWithExp>results= list.stream().
                sorted(
                        Comparator.comparingInt(EmployeeWithExp::getExperience)
                                .thenComparing(
                                        Comparator.comparingInt(e -> e.getSkills().size()
                                        )
                                )
                                .reversed()
                ).collect(Collectors.toList());
results.forEach(e-> System.out.println(e.getName()+" "+e.getExperience() + " "+e.getSkills().size()));

    }
    //get highest experience with highest skills

}

@Data
@Builder
@NoArgsConstructor
@AllArgsConstructor
@ToString
class EmployeeWithExp {
    private Long id;
    private String name;
    int experience;
    private List<String> skills;


}