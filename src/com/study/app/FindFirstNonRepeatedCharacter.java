package com.study.app;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FindFirstNonRepeatedCharacter {

	public static void main(String[] args) {
		String input = "programming";

		Character result = input.chars() // Convert String → IntStream (each character as int)
		        .mapToObj(c -> (char) c) // Convert each int back to Character
		        .collect(Collectors.groupingBy(Function.identity(), LinkedHashMap::new, Collectors.counting()))
		        // Group by character → Count occurrences → Maintain insertion order
		        .entrySet().stream()
		        .filter(e -> e.getValue() == 1) // Only keep characters appearing once
		        .map(Map.Entry::getKey) // Get the character (key)
		        .findFirst() // Get first such character
		        .orElse(null); // Return null if none found
		
		System.out.println("First non-repeated character: " + result);
	}

}
