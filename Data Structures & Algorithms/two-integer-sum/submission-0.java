class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> tracker = new HashMap<>();
for(int i=0; i<nums.length; i++){
	if( tracker.containsKey(nums[i])){
return new int[] {tracker.get(nums[i]) , i};
}
tracker.put(target-nums[i],i);
	}
return new int [] {0,0};

    }
}
