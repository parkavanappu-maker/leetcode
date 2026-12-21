class Solution {
    int count(int[][] g) {
        int m = g.length, n = g[0].length;
        boolean[][] v = new boolean[m][n];
        int c = 0;

        for(int i = 0; i  <m; i++)
         for(int j = 0; j < n; j++)
         if (g[i][j] == 1 && !v[i][j]) {
            dfs(g, v, i, j);
            c++;
         }
         return c;
    }

    void dfs(int[][] g, boolean[][] v, int i, int j) {
        if (i < 0 || j < 0 || i>= g.length || j >= g[0].length || g[i][j] == 0 || v[i][j])
        return ;

        v[i][j] = true;
        dfs(g,v,i+1,j);
        dfs(g,v,i-1,j);
        dfs(g,v,i,j+1);
        dfs(g,v,i,j-1);
    }
    public int minDays(int[][] grid) {
        if (count(grid) != 1) return 0;

        for(int i = 0; i < grid.length; i++) {
            for( int j = 0; j < grid[0].length; j++) {
                if (grid[i][j] == 1) {
                    grid[i][j] = 0;
                    if (count(grid) != 1) return 1;
                    grid[i][j] = 1;
                }
            }
        }
        return 2;
        
    }
}