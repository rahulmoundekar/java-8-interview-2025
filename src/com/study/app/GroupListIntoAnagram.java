package com.study.app;

import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

public class GroupListIntoAnagram {

	/* Given a list of words, group them into lists of anagrams with java 8 */

	public static void main(String[] args) {

		List<String> words = Arrays.asList("bat", "tab", "eat", "tea", "tan", "nat");

		List<List<String>> result = words.stream()
				.collect(Collectors.groupingBy(word -> {
					char[] chars = word.toCharArray();
					Arrays.sort(chars);
					return new String(chars); // sorted word as key
					}
				)).values().stream().collect(Collectors.toList());

		System.out.println(result);
	}

}
