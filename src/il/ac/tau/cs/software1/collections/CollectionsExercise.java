package il.ac.tau.cs.software1.collections;

import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Collections;
import java.util.ArrayList;
import java.util.HashMap;
import java.util.Comparator;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Map<String, Integer>> repMap = new HashMap<>();
		for (Map<Character, Set<String>> map : mapsList) {
			map.forEach((key, value) -> {
				for (String str : value) {
					repMap.putIfAbsent(key, new HashMap<>());
					Map<String, Integer> innerMap = repMap.get(key);
					innerMap.put(str, innerMap.getOrDefault(str, 0) + 1);
				}
			});
		}
		Map<Character, Integer> resultMap = new HashMap<>();
		repMap.forEach((key, innerMap) -> {
			int maxCount = innerMap.isEmpty() ? 0 : Collections.max(innerMap.values());
			resultMap.put(key, maxCount);
		});
		return resultMap;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */

	public static Comparator<Integer> comparatorByP(int p) {
		return (a, b) -> {
			return Double.compare(Math.cos(a % p), Math.cos(b % p));
		};
	}

	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sorted = new ArrayList<>(lst);
		Collections.sort(sorted, comparatorByP(p));
		return sorted;
	}
}
