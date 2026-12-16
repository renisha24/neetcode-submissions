class Solution {
    public boolean isAnagram(String s, String t) {
	if(s.length()!= t.length()){
				return false;
			}
		int[] tracker = new int[128];
		for(int i=0;i<s.length();i++){
			tracker[s.charAt(i)]++;
			tracker[t.charAt(i)]--;
		}
		for(int val : tracker){
			if(val!=0){
				return false;

			}
		}
		return true;


    }
}
