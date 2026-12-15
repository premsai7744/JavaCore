package com.premit.demo.advancedflatmap;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class Test {
	public static void main(String[] args) {
		List<Employee> list = Arrays.asList(new Employee("Ram", Arrays.asList("Java", "Spring Boot", "SQL")),
				                            new Employee("Raj", Arrays.asList("Python", "Java")),
				                            new Employee("Siri", Arrays.asList("JavaScript", "HTML", "CSS"))); 
		
		System.out.println("==Extract all employee skills into one List<String> using flatMap()==");
		List<String> allSkills = list.stream()
		.flatMap(emp->emp.getEmpSkills().stream())
		.collect(Collectors.toList());
		System.out.println("allSkills : "+allSkills);
		
		System.out.println("==Extract all skills and print each skill separately using flatMap() and forEach()==");
		list.stream()
		.flatMap(emp->emp.getEmpSkills().stream())
		.forEach(System.out::println);
		
		System.out.println("==Extract all skills, remove duplicate skills using distinct(), and collect them into a List.==");
		List<String> allSkillsWithoutDuplicates = list.stream()
		.flatMap(emp->emp.getEmpSkills().stream().distinct())
		.collect(Collectors.toList());
		System.out.println(allSkillsWithoutDuplicates);
		
		System.out.println("==Find all employees' skills that start with the letter J using flatMap() and filter().==");
		list.stream()
		.flatMap(emp->emp.getEmpSkills().stream().filter(skill->skill.startsWith("J")))
		.forEach(System.out::println);
		
		System.out.println("==Count the total number of skills across all employees using flatMap() and count().==");
		long countOfAllSkills = list.stream()
		.flatMap(emp->emp.getEmpSkills().stream())
		.count();
		System.out.println("countOfAllSkills : "+countOfAllSkills);
	}
}
