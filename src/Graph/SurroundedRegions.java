package Graph;

public class SurroundedRegions {
    public static void main(String[] args) {
        char v[][] = {{'X', 'X', 'X','X'},
                {'X', 'O', 'O','X'},
                {'X', 'X', 'O','X'},
                {'X', 'O', 'X','X'}};
        solve(v);

    }

    private static void dfs(char[][] board, int[][] visited, int row, int col, int[] drow, int[] dcol) {
        visited[row][col] = 1;
        for (int i = 0; i < 4; i++) {
            int nrow = row + drow[i];
            int ncol = col + dcol[i];
            if (nrow >= 0 && nrow < board.length && ncol >= 0 && ncol < board[0].length && visited[nrow][ncol] == 0 && board[nrow][ncol] == 'O') {
                dfs(board, visited, nrow, ncol, drow, dcol);
            }
        }

    }


    public static void solve(char[][] board) {
        int n = board.length;
        int m = board[0].length;
        int[][] visited = new int[n][m];
        int[] drow = {-1, 0, 1, 0};
        int[] dcol = {0, 1, 0, -1};
        //row
        for (int i = 0; i < m; i++) {
            if (board[0][i] == 'O' && visited[0][i] != 1) {
                dfs(board, visited, 0, i, drow, dcol);
            }
            if (board[n - 1][i] == 'O' && visited[n - 1][i] != 1) {
                dfs(board, visited, n - 1, i, drow, dcol);
            }
        }
        //column
        for (int j = 0; j < n; j++) {
            if (board[j][0] == 'O' && visited[j][0] != 1) {
                dfs(board, visited, j, 0, drow, dcol);
            }
            if (board[j][m - 1] == 'O' && visited[j][m - 1] != 1) {
                dfs(board, visited, j, m - 1, drow, dcol);
            }
        }

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (visited[i][j] == 0 && board[i][j] == 'O') {
                    board[i][j] = 'X';
                }
            }
        }


    }
}
