package com.premit.demo;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Stream;

public class DemoMain3 {
	public static void main(String[] args) {
        System.out.println("==map()==");
        List<List<String>> list = Arrays.asList(List.of("A","B"),List.of("C","D"));
        Stream<List<String>> stream = list.stream();
        Stream<Stream<String>> outerStream = stream.map(lst->lst.stream());
        outerStream.forEach(innerStream->innerStream.forEach(System.out::println));

        System.out.println("==flatMap()==");
        List<List<String>> list1 = Arrays.asList(List.of("A","B"),List.of("C","D"));
        Stream<List<String>> stream1 = list1.stream();
        Stream<String> outerStream1 = stream1.flatMap(lt->lt.stream());
        outerStream1.forEach(System.out::println);
	}
}
