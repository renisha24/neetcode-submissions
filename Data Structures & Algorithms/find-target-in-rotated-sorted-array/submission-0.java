class Solution {
    public int search(int[] nums, int target) {
        return bst(nums,0, nums.length-1, target);
    }
    public int bst(int[] nums, int l, int r, int target) {
    if (l > r) {
        return -1;
    }
    int m = l + (r - l) / 2;
    if (nums[m] == target) {
        return m;
    }

    // Left half is sorted
    if (nums[l] <= nums[m]) {
        if (target >= nums[l] && target < nums[m]) {
            return bst(nums, l, m - 1, target);
        } else {
            return bst(nums, m + 1, r, target);
        }
    } 
    // Right half is sorted
    else {
        if (target > nums[m] && target <= nums[r]) {
            return bst(nums, m + 1, r, target);
        } else {
            return bst(nums, l, m - 1, target);
        }
    }
}
}
