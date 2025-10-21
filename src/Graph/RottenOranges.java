package Graph;

import java.util.LinkedList;
import java.util.Queue;

class Pairs {
    int row;
    int column;
    int time;

    Pairs(int row, int column, int time) {
        this.row = row;
        this.column = column;
        this.time = time;
    }
}

public class RottenOranges {
    public static void main(String[] args) {
        int v[][] = {{2, 1, 0, 2, 1},
                {1, 0, 1, 2, 1},
                {1, 0, 0, 2, 1}};

        System.out.println("Max time incurred: "
                + orangesRotting(v));
    }

    //bfs traversal
    public static int orangesRotting(int[][] grid) {
        Queue<Pairs> q = new LinkedList<>();
        int n = grid.length;
        int m = grid[0].length;
        int freshOranges = 0;

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 2) {
                    q.add(new Pairs(i, j, 0));
                } else if (grid[i][j] == 1) {
                    freshOranges++;
                }
            }
        }
        int times = 0;
        int[] rowOpt = {-1, 0, 1, 0};
        int[] colOpt = {0, 1, 0, -1};


        while (!q.isEmpty()) {
            int row = q.peek().row;
            int col = q.peek().column;
            int sec = q.peek().time;
            q.poll();
            times = Math.max(times, sec);

            for (int i = 0; i < 4; i++) {
                int nr = row + rowOpt[i];
                int nc = col + colOpt[i];

                if (nr >= 0 && nr < n && nc >= 0 && nc < m && grid[nr][nc] == 1) {

                    q.add(new Pairs(nr, nc, sec + 1));
                    grid[nr][nc]=2;
                    freshOranges--;
                }
            }
        }
        return freshOranges != 0 ? -1 : times;
    }
}
