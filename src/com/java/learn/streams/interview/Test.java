package com.java.learn.streams.interview;

import java.util.Scanner;
import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.Map;
import java.util.List;
import java.util.function.Function;


public class Test {

	public static void main(String[] args) {
		
		Scanner sc=new Scanner(System.in);
		
		String value=sc.nextLine();
		
		Map<String,List<String>> ans=Arrays.stream(value.split("")).collect(Collectors.groupingBy(s->s));
		
		System.out.println(ans);
		
		Map<String,Long> ans1=Arrays.stream(value.split("")).filter(x-> !x.equals(" ")).collect(Collectors.groupingBy(Function.identity(),Collectors.counting()));
		
		System.out.println(ans1);

	}

}
