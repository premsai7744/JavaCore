package com.premit.demo2;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class Test {
    static void main() {
        List<Employee> employees = Arrays.asList(
                new Employee(101, "Ram", 25000),
                new Employee(102, "Sai", 45000),
                new Employee(103, "Krishna", 35000),
                new Employee(104, "Arjun", 55000),
                new Employee(105, "Ravi", 30000)
        );
        System.out.println("==employees==");
        employees.forEach(System.out::println);

        //Requirement 1: Find employees whose salary is greater than 30,000
        System.out.println("==Find employees whose salary is greater than 30,000==");
        employees.stream()
                .filter(employee -> employee.getEmployeeSalary()>30000)
                .forEach(System.out::println);

        //Requirement 2 : Extract only employee names
        System.out.println("==Extract only employee names==");
        employees.stream()
                .map(employee -> employee.getEmployeeName())
                .forEach(System.out::println);

        //Requirement 3 : Sort employees by salary (ascending)
        System.out.println("==Sort employees by salary (ascending)==");
        System.out.println("Using compare(T,T)");
        employees.stream()
                .sorted((e1,e2)->{
                    return (int)e1.getEmployeeSalary()-(int)e2.getEmployeeSalary();
                }).forEach(System.out::println);

                      //or

        System.out.println("Using Comparator.comparingDouble");
        employees.stream()
                .sorted(Comparator.comparingDouble(emp->emp.getEmployeeSalary()))
                .forEach(System.out::println);

        //Requirement 4: Find the highest-paid employee
        System.out.println("==Find the highest-paid employee==");
        Optional<Employee> optionalEmployee = employees.stream()
                .distinct()
                .max((e1,e2)->{
                    return (int)e1.getEmployeeSalary()-(int)e2.getEmployeeSalary();
                });
        Employee highestPaidEmployee = optionalEmployee.get();
        System.out.println("highestPaidEmployee : "+highestPaidEmployee);

        //or
        System.out.println("using Compartor.comparingDouble : Highest paid employee :");
        employees.stream()
                .max(Comparator.comparingDouble(Employee::getEmployeeSalary))
                .ifPresent(System.out::println);

        //Requirement 5 : Calculate total salary
        System.out.println("==Calculate total salary==");
        Double totalSalary = employees.stream()
                .map(employee -> employee.getEmployeeSalary())
                .reduce(0.0,(sal1,sal2)->sal1+sal2);
        System.out.println("TotalSalary : "+totalSalary);

        //Requirement 6 : Collect employees earning more than 30,000 into another List
        System.out.println("==Collect employees earning more than 30,000 into another List==");
        List<Employee> employeeListGreaterThan30000 = employees.stream()
                .filter(employee -> employee.getEmployeeSalary()>30000)
                .collect(Collectors.toList());
        employeeListGreaterThan30000.forEach(System.out::println);

        //Requirement 7 : Print employees salaries earning more than 40000
        System.out.println("==Print employees salaries earning more than 40000==");
        employees.stream().filter(employee -> employee.getEmployeeSalary()>40000.00).forEach(System.out::println);

        //Requirement 8 : Print employees names with capital letters.
        System.out.println("==Print employees names with capital letters.==");
        employees.stream().map(e->e.getEmployeeName().toUpperCase()).forEach(System.out::println);

        //Requirement 9 : Count all employees
        System.out.println("==Count all employees");
        long count = employees.stream().count();
        System.out.println("count : "+count);

        //Requrement 10: Get employee with lowest salary
        System.out.println("==Get employee with lowest salary==");
        Employee empWithLowestSalary = employees.stream().min((e1,e2)->(int)e1.getEmployeeSalary()-(int)e2.getEmployeeSalary()).get();
        System.out.println("empWithLowestSalary:"+empWithLowestSalary);

        //Requirement 11 : Print minimum employee salary.
        System.out.println("==Print min employee salary==");
        employees.stream().min(Comparator.comparingDouble(Employee::getEmployeeSalary))
                .ifPresent(System.out::println);

        //Requrement 12 : Get all emp salaries
        System.out.println("==All Emp salaries==");
        employees.stream()
                .map(emp->emp.getEmployeeSalary())
                .sorted(Comparator.reverseOrder())
                .forEach(System.out::println);


        //Requrement 13 : Second highest salary
        System.out.println("==Second highest salary:==");
        employees.stream()
                .map(emp->emp.getEmployeeSalary())
                .sorted(Comparator.reverseOrder())
                .skip(1)
                .findFirst()
                .ifPresent(System.out::println);

        // Requirement 14 : Find employees whose names start with 'A'.
        System.out.println("==Find employees whose names start with 'A'==");
        employees.stream()
                .filter(employee -> employee.getEmployeeName().startsWith("A"))
                .forEach(System.out::println);

        //Requirement 15 : Calculate the average salary of all employees
        System.out.println("==Calculate the average salary of all employees==");
                employees.stream()
                     .mapToDouble(emp->emp.getEmployeeSalary())
                     .average().ifPresent(System.out::println);

        //Requirement 17 : Find the total salary of employees earning more than 30,000
        System.out.println("==Find the total salary of employees earning more than 30,000==");
        double totalSalaryOfEmpsGreaterThan30000 = employees.stream()
                .filter(emp->emp.getEmployeeSalary()>30000.00)
                .map(emp->emp.getEmployeeSalary())
                .reduce(0.0,(sal1,sal2)->sal1+sal2);
        System.out.println("totalSalaryOfEmpsGreaterThan30000 : "+totalSalaryOfEmpsGreaterThan30000);

        //Requirement 18 : Create a List containing only employee names, sorted alphabetically.
        System.out.println("==Create a List containing only employee names, sorted alphabetically.==");
        List<String> empNames = employees.stream()
                .map(employee -> employee.getEmployeeName())
                .sorted()
                .toList();
        empNames.forEach(System.out::println);
        
        //Requirement 19: Calculate the total salary of all employees using mapToDouble().
        System.out.println("==Calculate the total salary of all employees using mapToDouble().==");
        double totalEmpsSalary = employees.stream()
        .mapToDouble(Employee::getEmployeeSalary)
        .sum();
        System.out.println("totalEmpsSalary : "+totalEmpsSalary);
    
        //Requirement 20: Find the average salary using mapToDouble().
        System.out.println("==Find the average salary using mapToDouble().==");
        System.out.print("averageSalary : ");
        employees.stream()
        .mapToDouble(Employee::getEmployeeSalary)
        .average()
        .ifPresent(System.out::println);
        
        //Requirement 21: Find the highest salary using mapToDouble().
        System.out.println("==Find the highest salary using mapToDouble().==");
        System.out.print("highestSalary : ");
        employees.stream()
        .mapToDouble(Employee::getEmployeeSalary)
        .distinct()
        .max()
        .ifPresent(System.out::println);
        
        //Requirement 22: Given List<String> numbers = Arrays.asList("10", "20", "30"), calculate the total using mapToInt().
        System.out.println("==Given List<String> numbers = Arrays.asList(\"10\", \"20\", \"30\"), calculate the total using mapToInt().==");
        List<String> numbers = Arrays.asList("10","20","30");
        int sumOfNumbers = numbers.stream()
        .mapToInt(Integer::parseInt)
        .sum();
        System.out.println("sumOfNumbers : "+sumOfNumbers);
        
      //Requirement 22: Given List<Long> values = Arrays.asList(100L, 200L, 300L), calculate the total using mapToLong().
        System.out.println("==Given List<Long> values = Arrays.asList(100L, 200L, 300L), calculate the total using mapToLong().==");
        List<Long> values = Arrays.asList(100L, 200L, 300L);
        long sumOfValues = values.stream()
        .mapToLong(v->v)
        .sum();
        System.out.println("sumOfValues : "+sumOfValues);
        
        
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    
    }
}
