package Lab7s1;

import java.io.FileWriter;
import java.io.IOException;
import java.io.PrintWriter;

public class RougeLike {
    public static void rougeStart(int[][] grid) throws IOException{
    long[][] sup = new long[grid.length][grid[0].length];
    sup[0][0] = grid[0][0];
    for(int i=1; i<grid[0].length;i++){
        sup[0][i]=grid[0][i] + sup[0][i-1];
    }
    for(int i=1; i<grid.length;i++){
        sup[i][0]=grid[i][0] + sup[i-1][0];
    }
    for (int i =1; i<grid.length;i++){
        for(int j =1; j<grid[i].length;j++){
            sup[i][j]=grid[i][j]+Math.max(sup[i-1][j],sup[i][j-1]);
        }
    }
    StringBuilder path = new StringBuilder();
        int i = grid.length - 1, j = grid[0].length - 1;
        while (i > 0 || j > 0) {
            if (i == 0) {
                path.append('R'); j--;
            } else if (j == 0) {
                path.append('D'); i--;
            } else if (sup[i-1][j] >= sup[i][j-1]) {
                path.append('D'); i--;
            } else {
                path.append('R'); j--;
            }
        }
        path.reverse();

        try (PrintWriter pw = new PrintWriter(new FileWriter("roguelike-output.txt"))) {
            pw.println(sup[grid.length-1][grid[0].length-1]);
            pw.println(path);
        }
    }
}
