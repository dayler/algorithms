/**
 * LeetCode 200: Number of Islands
 *
 * Description:
 * Given an m x n 2D binary grid grid which represents a map of '1's (land) and '0's (water),
 * return the number of islands.
 *
 * An island is surrounded by water and is formed by connecting adjacent lands horizontally
 * or vertically. You may assume all four edges of the grid are all surrounded by water.
 *
 * Example 1:
 * Input: grid = [
 *   ["1","1","1","1","0"],
 *   ["1","1","0","1","0"],
 *   ["1","1","0","0","0"],
 *   ["0","0","0","0","0"]
 * ]
 * Output: 1
 *
 * Example 2:
 * Input: grid = [
 *   ["1","1","0","0","0"],
 *   ["1","1","0","0","0"],
 *   ["0","0","1","0","0"],
 *   ["0","0","0","1","1"]
 * ]
 * Output: 3
 */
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
