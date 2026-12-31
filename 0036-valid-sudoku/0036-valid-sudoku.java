class Solution {
    public boolean isValidSudoku(char[][] board) {
        //Check Row
        for (int i = 0; i < 9; i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                char ch = board[i][j];
                if (ch == '.')
                    continue;
                if (!set.add(ch))
                    return false;
            }
        }
        //Check Column
        for (int i = 0; i < 9; i++) {
            HashSet<Character> set = new HashSet<>();
            for (int j = 0; j < 9; j++) {
                char ch = board[j][i];
                if (ch == '.')
                    continue;
                if (!set.add(ch))
                    return false;
            }
        }
        //Check Grid
        for (int i = 0; i < 9; i += 3) {
            for (int j = 0; j < 9; j += 3) {
                HashSet<Character> set = new HashSet<>();
                for (int r = i; r < i + 3; r++) {
                    for (int c = j; c < j + 3; c++) {
                        char ch = board[r][c];
                        if (ch == '.')
                            continue;
                        if (!set.add(ch))
                            return false;
                    }
                }
            }
        }
        return true;
    }
}