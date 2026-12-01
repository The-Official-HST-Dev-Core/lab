package Lab8s1;

public class PreSum {
    private final long[] pref;
    public PreSum(int[] a) {
        pref = new long[a.length + 1];
        for (int i = 0; i < a.length; i++) {
            pref[i + 1] = pref[i] + a[i];
        }
    }

    public long lightWorkNoReaction(int l, int r) {
        return pref[r + 1] - pref[l];
    }
}
