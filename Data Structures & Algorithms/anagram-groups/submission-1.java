class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        HashMap<String, ArrayList<String>> tracker = new HashMap<>();
		for(String str : strs){
			int[] anagram = new int[128];
			for( char c: str.toCharArray()){
			anagram[c]++;
			}
			String stringKey = Arrays.toString(anagram);
			tracker.putIfAbsent(stringKey, new ArrayList<String>() );
			tracker.get(stringKey).add(str);
		}
return new ArrayList<>(tracker.values());

    }
}
