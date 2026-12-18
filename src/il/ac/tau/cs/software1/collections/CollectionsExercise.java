package il.ac.tau.cs.software1.collections;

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
    Map<Character, Map<String, Integer>> counts = new HashMap<>();
    Map<Character, Integer> max = new HashMap<>();

    for (Map<Character, Set<String>> map : mapsList) {
        for (Map.Entry<Character, Set<String>> entry : map.entrySet()) {
            Character key = entry.getKey();
            max.putIfAbsent(key, 0); // handles keys mapped only to empty sets
            Map<String, Integer> strCounts = counts.computeIfAbsent(key, k -> new HashMap<>());

            for (String value : entry.getValue()) {
                int newCount = strCounts.merge(value, 1, Integer::sum);
                max.merge(key, newCount, Math::max);
            }
        }
    }
    return max;
}
	

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> sortedList = new java.util.ArrayList<>(lst);
		java.util.Collections.sort(sortedList, weirdComparator(p));
		return sortedList;
	}
	private static java.util.Comparator<Integer> weirdComparator(int p) {
		return (a, b) -> {
			int modA = a % p;
			int modB = b % p;
				return Double.compare(Math.cos(modA), Math.cos(modB));
		};
	}
}
