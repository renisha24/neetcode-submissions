class Solution {
    public boolean isValidSudoku(char[][] board) {
        Map<Integer, int[]> seen = new HashMap<>();
        for (int i = 0; i < board.length; i++) {
            for (int j = 0; j < board.length; j++) {
                if (board[i][j] == '.') {
                    continue;
                }
                int val = board[i][j] - '1';
                int[] seenRow = seen.getOrDefault(i, new int[9]);
                if (seenRow[val] != 0) {
                    return false;
                } else {
                    seenRow[val] = 1;
                }
                seen.put(i, seenRow);
                int[] seenCol = seen.getOrDefault(j + 9, new int[9]);
                if (seenCol[val] != 0) {
                    return false;
                } else {
                    seenCol[val] = 1;
                }
                seen.put(j + 9, seenCol);
                int sq = i / 3 * 3 + j / 3;
                int[] seenSquare = seen.getOrDefault(sq + 18, new int[9]);
                if (seenSquare[val] != 0) {
                    return false;
                } else {
                    seenSquare[val] = 1;
                }
                seen.put(sq + 18, seenSquare);
            }
        }
        return true;
    }
}
