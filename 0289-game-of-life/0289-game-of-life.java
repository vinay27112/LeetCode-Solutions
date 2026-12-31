class Solution {
    public void gameOfLife(int[][] board) {
        int m = board.length;
        int n = board[0].length;
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                int count = 0;
                for (int a = i - 1; a <= i + 1; a++) {
                    for (int b = j - 1; b <= j + 1; b++) {
                        if (a >= 0 && a < m && b >= 0 && b < n && !(a == i && b == j)) {
                            if (board[a][b] == 1 || board[a][b] == 3)
                                count++;
                        }
                    }
                }
                if ((board[i][j] == 1 || board[i][j] == 3) &&
                        (count < 2 || count > 3))
                    board[i][j] = 3;
                if ((board[i][j] == 0 || board[i][j] == 4) && count == 3)
                    board[i][j] = 4;
            }
        }
        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (board[i][j] == 3)
                    board[i][j] = 0;
                if (board[i][j] == 4)
                    board[i][j] = 1;
            }
        }
    }
}