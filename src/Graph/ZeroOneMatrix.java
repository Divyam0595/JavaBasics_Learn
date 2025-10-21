package Graph;

import java.util.LinkedList;
import java.util.Queue;

public class ZeroOneMatrix {
    public static void main(String[] args) {
        int v[][] = {{0, 0, 0},
                {0, 1, 0},
                {1, 1, 1}};

        //System.out.println("Max time incurred: "+ nearest(v));
        System.out.println("Max time incurred: "
                + nearest_leetcode(v));

    }

    public static int[][] nearest(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] visited = new int[n][m];
        int[][] dist = new int[n][m];
        Queue<Pairs> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 1) {
                    q.add(new Pairs(i, j, 0));
                }
            }
        }
        while (!q.isEmpty()) {
            int row = q.peek().row;
            int col = q.peek().column;
            int step = q.peek().time;

            q.remove();
            dist[row][col] = step;
            int[] drow = {-1, 0, 1, 0};
            int[] dcol = {0, 1, 0, -1};
            for (int i = 0; i < 4; i++) {
                int rows = row + drow[i];
                int cols = col + dcol[i];

                if (rows >= 0 && rows < n && cols >= 0 && cols < m && visited[rows][cols] != 1 && grid[rows][cols] == 0) {
                    visited[rows][cols] = 1;
                    q.add(new Pairs(rows, cols, step + 1));
                }
            }
        }
        return dist;
    }

    /**
     * @Given an m x n binary matrix mat, return the distance of the nearest 0 for each cell.
     * <p>
     * The distance between two adjacent cells is 1.
     */
    public static int[][] nearest_leetcode(int[][] grid) {
        int n = grid.length;
        int m = grid[0].length;
        int[][] visited = new int[n][m];
        int[][] dist = new int[n][m];
        Queue<Pairs> q = new LinkedList<>();

        for (int i = 0; i < n; i++) {
            for (int j = 0; j < m; j++) {
                if (grid[i][j] == 0) {
                    q.add(new Pairs(i, j, 0));
                }
            }
        }
        while (!q.isEmpty()) {
            int row = q.peek().row;
            int col = q.peek().column;
            int step = q.peek().time;
            q.remove();
            dist[row][col] = step;
            int[] drow = {-1, 0, 1, 0};
            int[] dcol = {0, 1, 0, -1};
            for (int i = 0; i < 4; i++) {
                int rows = row + drow[i];
                int cols = col + dcol[i];

                if (rows >= 0 && rows < n && cols >= 0 && cols < m && visited[rows][cols] != 1 && grid[rows][cols] == 1) {
                    visited[rows][cols] = 1;
                    q.add(new Pairs(rows, cols, step + 1));
                }
            }
        }
        return dist;
    }

}
