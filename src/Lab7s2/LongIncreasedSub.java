package Lab7s2;

import java.util.ArrayList;
import java.util.Collections;
import java.util.List;

public class LongIncreasedSub {
    public static List<Integer> longestIncreasing(List<Integer> a) {

        int n = a.size();
        if (n == 0) {return new ArrayList<>();}

        int[] e = new int[n];
        int bestLen = 1;
        int bestEnd = 0;
        int foundyou =0;

        for (int i = 0; i < n; i++) {
            e[i] = 1;
            for (int j = 0; j < i; j++) {
                if (a.get(j) < a.get(i) && e[j] + 1 > e[i]) {
                    e[i] = e[j] + 1;
                }
            }
            if (e[i] > bestLen) {
                bestLen = e[i];
                foundyou = i;
            }
        }

        List<Integer> result = new ArrayList<>();
        int cur = bestEnd;
        while (cur != -1) {
            result.add(a.get(cur));
            int next = -1;
            for (int j = cur - 1; j >= 0; j--) {
                if (a.get(j) < a.get(cur) && e[j] == e[cur] - 1) {
                    next = j;
                    break;
                }
            }
            cur = next;
        }
        Collections.reverse(result);
        return result;
    }
}
