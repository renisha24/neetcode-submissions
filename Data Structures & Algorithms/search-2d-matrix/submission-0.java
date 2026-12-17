class Solution {
    public boolean searchMatrix(int[][] matrix, int target) {
        int i = 0;
        while (i < matrix.length && matrix[i][0] <= target) {
            i++;
        }
        if (i == 0) {
            return false;
        }
        return bst(matrix[i - 1], 0, matrix[0].length - 1, target);
    }

    public boolean bst(int[] a, int l, int r, int t) {
        if (l > r) {
            return false;
        }
        int m = l + (r - l) / 2;
        if (a[m] == t) {
            return true;
        }
        if (a[m] < t) {
            return bst(a, m + 1, r, t);
        } else {
            return bst(a, l, m - 1, t);
        }
    }
}