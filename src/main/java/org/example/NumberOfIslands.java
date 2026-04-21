package org.example;

public class NumberOfIslands {

    public static void main(String[] args) {
        char[][] grid = new char[][] {
                {'1','1','0','0','0'},
                {'1','1','0','0','0'},
                {'0','0','1','0','0'},
                {'0','0','0','1','1'}
        };
        // Depth-First Search
        System.out.println("DFS: " + numberOfIslandsDFS(grid));
    }

    static int numberOfIslandsDFS(char[][] grid) {
        int count = 0;
        // iterate over matrix
        for (int i = 0; i < grid.length; i++) { // axis x
            for (int j = 0; j < grid[0].length; j++) { // axis y
                if (grid[i][j] == '1') {
                    // found earth
                    count++;
                    walkThroughDFS(grid, i, j);
                }
            }
        }
        return count;
    }

    private static void walkThroughDFS(char[][] grid, int i, int j) {
        // check if it is in its limits.
        int rowCount = grid.length;
        int colCount = grid[0].length;
        if (i < 0 || i >= rowCount || j < 0 || j >= colCount || grid[i][j] == '0') {
            return;
        }
        // sink earth
        grid[i][j] = '0';
        // walk right
        walkThroughDFS(grid, i,  j + 1);
        // walk left
        walkThroughDFS(grid, i, j - 1);
        // walk above
        walkThroughDFS(grid, i -1, j );
        // walk below
        walkThroughDFS(grid, i + 1, j);
    }
}
