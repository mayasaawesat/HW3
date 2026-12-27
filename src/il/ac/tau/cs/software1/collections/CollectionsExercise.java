package il.ac.tau.cs.software1.collections;

import java.util.ArrayList;
import java.util.Collection;
import java.util.HashMap;
import java.util.List;
import java.util.Map;
import java.util.Set;
import java.util.Comparator;
import java.util.Collections;



public class CollectionsExercise {

	/*
	 * @pre: mapsList != null && mapsList.size() > 0
	 * @post: the given list and the maps in it are not changed
	 */
	public static Map<Character, Integer> processDicts(List<Map<Character, Set<String>>> mapsList) { // Question 14
		Map<Character,Map<String,Integer>> cnts=new HashMap<>();
		Map<Character,Integer>output=new HashMap<>();
		for (Map<Character,Set<String>> dict:mapsList){
			for(Character c:dict.keySet()){
				if(!cnts.containsKey(c)){
					cnts.put(c,new HashMap<>());
				}
				Map<String,Integer> map=cnts.get(c);
				for(String str: dict.get(c)){
					if(map.containsKey(str)){
						map.put(str,map.get(str)+1);
					}
					else{
						map.put(str,1);
					}


				}
			}
		}
		for (Character c:cnts.keySet()){
			int max=0;
			for(Integer cnt:cnts.get(c).values()){
				if (cnt>max){
					max=cnt;
				}

			}
			output.put(c,max);
		}
		return output;
	}

	/*
	 * @pre: p is a prime number
	 * @pre: the numbers in lst are not negative
	 * @post: lst is not changed
	 */
	public static class comparator1 implements Comparator<Integer>{
		private int p;
		public comparator1(int p){
			this.p=p;
		}
		@Override 
		public int compare(Integer x,Integer y){
				double a=Math.cos(x%p);
				double b=Math.cos(y%p);
				if (a<b){
					return -1;

				}
				else if(a>b){
					return 1;
				}
				else{
					return 0;
				}

			}
						
		
	}
	public static List<Integer> weirdSort(List<Integer> lst, int p) { // Question 15
		List<Integer> output =new ArrayList<>(lst);			

		Collections.sort(output,new comparator1(p));

		return output;
	}
}
