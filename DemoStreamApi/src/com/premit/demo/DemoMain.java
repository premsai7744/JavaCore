package com.premit.demo;


import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;

public class DemoMain {
    static void main() {
        List<Employee> employeeList = Arrays.asList(new Employee(101,"Ram",40000),
                                                    new Employee(102,"Raj",30000),
                                                    new Employee(103,"Shiva",50000),
                                                    new Employee(104,"Sai",20000),
                                                    new Employee(105,"Ganaga",60000),
                                                    new Employee(106,"Siri",20000));

        /*
        Requirement:
        =>Collect all employees whose salary>30000
        =>Collect all employee names
        =>Arrange all employee names in alphabetical order.
        =>Print names.
         */

      
        //1.Without using streams, you need to use multiple loops and conditions.

        /*
        List<String> empNamesList = new ArrayList<>();
        for(Employee e : employeeList){
            empNamesList.add(e.getName());
        }
        empNamesList.sort((e1,e2)->e1.compareTo(e2));
        System.out.println("empNamesList:");
        for(String empName : empNamesList){
            System.out.println(empName);
        }
      */
        
        //2.With using streams, No need of multiple loops and conditions, It looks as a simple pipeline.
        List<String> empNamesList = employeeList.stream()
                .filter(employee -> employee.getSalary()>30000 )
                .map(employee -> employee.getName())
                .sorted()
                .toList();
        System.out.println(empNamesList);
        
        
        

    }
}
