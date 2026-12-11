package com.premit.demo;
import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;
public class DemoMain2 {
	public static void main(String[] args) {    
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

	        List<String> empNamesList = employeeList.stream()
	                                                .filter(employee -> employee.getSalary()>30000 )
	                                                .map(employee -> employee.getName())
	                                                .sorted()
	                                                .toList();
	        System.out.println(empNamesList);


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
	        //Intermediate operations.
	        //1.filter(Predicate): To select elements based on condition.
	        System.out.println("==filter(Predicate)==");
	        List<Integer> list = Arrays.asList(10,20,30,40,50);
	        list.stream()
	                .filter(n->n>20)
	                .forEach(System.out::println);

	        //2.map(Function): To transform elements into another value.
	        System.out.println("==map(Function)==");
	        List<Integer> list2 = Arrays.asList(10,20,30);
	        list2.stream()
	                .map(n->n*2)
	                .forEach(System.out::println);

	        //3.sorted(): To sort elements.
	        System.out.println("==sorted()==");
	        List<Integer> list3 = Arrays.asList(50,40,30,20,10);
	        list3.stream()
	                .sorted()
	                .forEach(System.out::println);

	        //4.distinct(): Removes duplicate elements.
	        System.out.println("==distinct()==");
	        List<Integer> list4 = Arrays.asList(10,10,20,20,30,30,40,40,50,50);
	        list4.stream()
	                .distinct()
	                .forEach(System.out::println);

	        //5.limit(): To limit no.of elements from stream.
	        System.out.println("==limit()==");
	        List<Integer> list5 = Arrays.asList(10,20,30,40,50,60,70,80,90,100);
	        list5.stream()
	                .limit(5)
	                .forEach(System.out::println);

	        //6.skip(): To skip no of elements from stream
	        System.out.println("==skip()==");
	        List<Integer> list6 = Arrays.asList(10,20,30,40,50,60,70,80,90,100);
	        list6.stream()
	                .skip(5)
	                .forEach(System.out::println);

	        //Terminal operations.
	        //1.count() : counts no.of elements.
	        System.out.println("==count==");
	        List<Integer> list7 = Arrays.asList(10,20,30,40,50);
	        long count = list7.stream()
	                          .count();
	        System.out.println("count : "+count);

	        //2.collect(): collects elements into collection.
	        System.out.println("==collect()==");
	        List<Integer> list8 = Arrays.asList(10,20,30,40,50);
	        List<Integer> list9 = list8.stream()
	                                   .filter(n->n>20)
	                                   .collect(Collectors.toList());
	        System.out.println("list9:"+list9);

	        //3.reduce(): combines elements into one result.
	        System.out.println("==result()==");
	        List<Integer> list10 = Arrays.asList(10, 20, 30, 40);
	        int sum = list10.stream()
	                .reduce(0,(a,b)->a+b);
	        System.out.println("sum:"+sum);
	}
}
