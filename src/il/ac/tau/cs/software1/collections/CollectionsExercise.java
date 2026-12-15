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
		// TODO: implement
		Map<Character, Map<String, Integer>> counts = new HashMap<>();
		Map<Character, Integer> result = new HashMap<>();

		for (Map<Character, Set<String>> dict : mapsList)
		{
			for (Character c : dict.keySet())
			{
				if (!counts.containsKey(c)) {
					counts.put(c, new HashMap<>());
				}
				if (!result.containsKey(c)) {
					result.put(c, 0);
				}

				Map<String, Integer> stringCounts = counts.get(c);
				Set<String> strings = dict.get(c);

				for (String s : strings)
				{
					int newCount = 1;
					if (stringCounts.containsKey(s)) {
						newCount = stringCounts.get(s) + 1;
					}
					stringCounts.put(s, newCount);

					if (newCount > result.get(c)) {
						result.put(c, newCount);
					}
				}
			}
		}

		return result;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		// TODO: implement
		return null;
	}
}
