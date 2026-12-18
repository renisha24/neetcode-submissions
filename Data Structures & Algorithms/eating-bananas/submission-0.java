class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int l = 1;
        int r = Arrays.stream(piles).max().getAsInt();
        return bst(piles, h, l, r, 0);
    }
    public int bst(int[] piles, int h, int l, int r, int res) {
        if (l > r) {
            return res;
        }
        int k = l + (r - l )/ 2;
        int numberOfHours = 0 ;
        for (int pile : piles) {
            numberOfHours += Math.ceil((double) pile / k);
        }
        if (numberOfHours <= h) {
            res = k;
            return bst(piles, h, l, k - 1, res);
        } else {
            return bst(piles, h, k + 1, r, res);
        }
    }
}
