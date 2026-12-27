package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collections;
import java.util.Comparator;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;

public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character, Integer> res = new HashMap<>();
		Map<Character, Map<String, Integer>> counts = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList) {
			for (Map.Entry<Character, Set<String>> entry : dict.entrySet()) {
				Character c = entry.getKey();
				res.putIfAbsent(c, 0);
				Map<String, Integer> stringCounts = counts.computeIfAbsent(c, k -> new HashMap<>());
				for (String s : entry.getValue()) {
					res.merge(c, stringCounts.merge(s, 1, Integer::sum), Math::max);
				}
			}
		}

		return res;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> res = new ArrayList<>(lst);
		Collections.sort(res, Comparator.comparingDouble(a -> Math.cos(a % p)));
		return res;
	}
}
