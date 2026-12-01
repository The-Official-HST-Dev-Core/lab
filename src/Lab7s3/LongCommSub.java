package Lab7s3;

import java.util.List;

public class LongCommSub {
    public static int lcs(List<Character> x, List<Character> y) {

        int n = x.size();
        int m = y.size();
        int[][] waw = new int[n + 1][m + 1];

        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= m; j++) {
                if (x.get(i - 1).equals(y.get(j - 1))) {
                    waw[i][j] = waw[i - 1][j - 1] + 1;
                }
                else{
                    waw[i][j] = Math.max(waw[i - 1][j], waw[i][j - 1]);
                }
            }
        }
        return waw[n][m];
    }
}
