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

		Map<Character,Map<String, Integer>> allKeys = new HashMap<>();


		for (Map<Character, Set<String>> dict : mapsList)
		{
			for (Character c : dict.keySet())
			{
				if(!allKeys.containsKey(c))
				{
					allKeys.put(c, new HashMap<>());
				}
				for (String str : dict.get(c))
				{
					if (allKeys.get(c).containsKey(str))
					{
						allKeys.get(c).put(str, allKeys.get(c).get(str) +1);
					}
					else
					{
						allKeys.get(c).put(str, 1);
					}
				}
			}
		}
		int curCount;
		Map<Character,Integer> retDict = new HashMap<>();
		for (Character c : allKeys.keySet())
		{
			curCount = 0;
			for (String str : allKeys.get(c).keySet())
			{
				curCount = Math.max(curCount, allKeys.get(c).get(str));
			}
			retDict.put(c,curCount);
		}
		return retDict;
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
