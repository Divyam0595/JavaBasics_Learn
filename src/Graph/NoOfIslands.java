package Graph;

import java.util.ArrayDeque;
import java.util.LinkedList;
import java.util.Queue;

class Pair {
    int first;
    int second;

    Pair(int first, int second) {
        this.first = first;
        this.second = second;
    }
}

public class NoOfIslands {
    public static void main(String[] args) {
        char[][] M = {

                {1, 1, 0, 0, 0},
                {1, 1, 0, 0, 0},
                {0, 0, 1, 0, 0},
                {0, 0, 0, 1, 1}
        };

        System.out.println(numIslands(M));
    }

    //BFS traversal
    public static int numIslands(char[][] grid) {
        if (grid == null || grid.length == 0) {
            return 0;
        }

        int numIslands = 0;
        int m = grid.length;
        int n = grid[0].length;
        int[][] directions = {{1, 0}, {-1, 0}, {0, 1}, {0, -1}};

        Queue<int[]> queue = new ArrayDeque<>();

        for (int i = 0; i < m; i++) {
            for (int j = 0; j < n; j++) {
                if (grid[i][j] == '1') {
                    numIslands++;
                    queue.offer(new int[]{i, j});

                    while (!queue.isEmpty()) {
                        int[] curr = queue.poll();
                        int x = curr[0];
                        int y = curr[1];

                        if (x < 0 || x >= m || y < 0 || y >= n || grid[x][y] != '1') {
                            continue;
                        }

                        grid[x][y] = '0'; // mark as visited

                        for (int[] dir : directions) {
                            int nx = x + dir[0];
                            int ny = y + dir[1];
                            if (nx >= 0 && nx < m && ny >= 0 && ny < n && grid[nx][ny] == '1') {
                                queue.offer(new int[]{nx, ny});
                            }
                        }
                    }
                }
            }
        }

        return numIslands;

    }

    public static void bfs(char[][] grid, int row, int column) {
        int[][] dirs = {{0,1}, {1,0}, {0, -1}, {-1, 0}};
        Queue<Pair> q = new LinkedList<>();
        q.add(new Pair(row, column));
        int n = grid.length;
        int m = grid[0].length;

        while (!q.isEmpty()) {
            Pair p= q.poll();
            int r = p.first;
            int c = p.second;


            if(r<0||r>=n||c<0||c>=m||grid[r][r]!=1){
                continue;
            }


            grid[row][column] = 0;

            for (int[] dir : dirs) {
                    int ir = r + dir[0];
                    int ic = c + dir[1];
                    if (ir >= 0 && ir < n && ic >= 0 && ic < m && grid[ir][ic] == 1) {
                        q.add(new Pair(ir, ic));
                    }
                }



        }


    }

    public static int numIslands_DFS(char[][] grid) {
        int n= grid.length;
        if(n==0)return 0;
        int m= grid[0].length;
        int count =0;
        for(int i=0;i<n;i++){
            for(int j=0;j<m;j++){
                if(grid[i][j]=='1'){
                    count++;
                    dfs(grid,i,j);
                }
            }
        }
        return count;
    }
    public static void dfs(char[][] grid, int row, int column){
        int n= grid.length;
        int m= grid[0].length;
        if(row<0||row>=n||column<0||column>=m||grid[row][column]!='1'){
            return;
        }
        grid[row][column]=0;
        dfs(grid,row+1,column);
        dfs(grid,row+-1,column);
        dfs(grid,row,column+1);
        dfs(grid,row,column-1);

    }



}
