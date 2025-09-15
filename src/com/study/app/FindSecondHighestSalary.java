package com.study.app;

import java.util.*;

class Employee {
	int id;
	String name;
	double salary;

	Employee(int id, String name, double salary) {
		this.id = id;
		this.name = name;
		this.salary = salary;
	}
}

public class FindSecondHighestSalary {

	public static void main(String[] args) {
		List<Employee> employees = Arrays.asList(
					new Employee(1, "John", 5000), 
					new Employee(2, "Jane", 7000),
					new Employee(3, "Mike", 9000), 
					new Employee(4, "Sara", 9000)
				);

		Optional<Double> secondHighest = employees.stream().map(e -> e.salary).distinct()
				.sorted(Comparator.reverseOrder()).skip(1).findFirst();

		System.out.println("Second Highest Salary: " + secondHighest.orElse(0.0));
	}

}
