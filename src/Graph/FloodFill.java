package Graph;

import java.util.ArrayList;
import java.util.LinkedList;
import java.util.List;
import java.util.Queue;

public class FloodFill {
    public static void main(String[] args) {
        int[][] img = {
                {1, 1, 1},
                {1, 1, 0},
                {1, 0, 1}
        };

        int x = 1, y = 1;
        int newClr = 3;

        //floodFill(img, x, y, newClr);
        floodFill_bfs(img, x, y, newClr);
        // Printing the updated img
        for (int[] row : img) {
            for (int val : row) {
                System.out.print(val + " ");
            }
            System.out.println();
        }

    }

    public static int[][] floodFill(int[][] image, int sr, int sc, int color) {
        int[] rows = {-1, 0, 1, 0};
        int[] cols = {-0, 1, 0, -1};
        int initialColour = image[sr][sc];

        dfs(image, sr, sc, color, rows, cols, initialColour);
        return image;

    }

    public static void dfs(int[][] image, int sr, int sc, int color, int[] rows, int[] cols, int initialColour) {
        image[sr][sc] = color;
        int n = image.length;
        int m = image[0].length;

        for (int i = 0; i < 4; i++) {
            int nr = sr + rows[i];
            int nc = sc + cols[i];

            if (nr >= 0 && nr < n && nc >= 0 && nc < m && image[nr][nc] == initialColour) {
                dfs(image, nr, nc, color, rows, cols, initialColour);
            }
        }
    }

    public static int[][] floodFill_bfs(int[][] image, int sr, int sc, int color) {
        int[] rows = {-1, 0, 1, 0};
        int[] cols = {-0, 1, 0, -1};
        int initialColour = image[sr][sc];

        bfs(image, sr, sc, color, rows, cols, initialColour);
        return image;

    }

    public static void bfs(int[][] image, int sr, int sc, int color, int[] rows, int[] cols, int initialColour) {
        image[sr][sc] = color;
        Queue<int[]> q = new LinkedList<>();
        int n = image.length;
        int m = image[0].length;

        q.add(new int[]{sr, sc});

        while (!q.isEmpty()) {
            int curr[] = q.poll();

            for (int i = 0; i < 4; i++) {
                int nr = curr[0] + rows[i];
                int nc = curr[1] + cols[i];
                if (nr >= 0 && nr < n && nc >= 0 && nc < m && image[nr][nc] == initialColour) {
                    image[nr][nc] = color;
                    q.add(new int[]{nr, nc});
                }
            }
        }
    }
}
