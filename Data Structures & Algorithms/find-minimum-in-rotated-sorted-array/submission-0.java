class Solution {
    public int findMin(int[] nums) {
        	return bst(nums,0, nums.length-1, 1000);
    }
    public int bst (int[] nums,int l, int r, int min){
			if(l>r){
				return min;
			}
			int m = l+(r-l)/2;
 			min = Math.min(min, nums[m]);
			if(nums[l]>nums[m]){
					return bst (nums,l,m-1, min);
			}else{
min = Math.min(min, nums[l]);
				return bst (nums,m+1,r, min);	
			}

		}

}
