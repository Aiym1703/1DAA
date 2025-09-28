package org.aitu.daa;

public class DeterministicSelect {
    public static int select(int[] a, int k, Metrics m) {
        if (k < 0 || k >= a.length) throw new IllegalArgumentException("k out of bounds");
        long t0 = System.nanoTime();
        int ans = selectRec(a, 0, a.length-1, k, m);
        m.timeNanos = System.nanoTime() - t0;
        return ans;
    }
    private static int selectRec(int[] a, int lo, int hi, int k, Metrics m) {
        while (true) {
            if (lo == hi) return a[lo];
            m.incDepth();
            int n = hi - lo + 1;
            int groups = (n + 4) / 5;
            for (int i=0;i<groups;i++) {
                int start = lo + i*5;
                int medianIdx = Util.medianOfFive(a, start, m);
                Util.swap(a, lo + i, medianIdx); m.swp();
            }
            int mom = selectRec(a, lo, lo + groups - 1, lo + groups/2, m);
            int momIdx = lo;
            for (int i=lo;i<=hi;i++) { m.cmp(); if (a[i]==mom) { momIdx=i; break; } }
            int p = Util.partition(a, lo, hi, momIdx, m);
            if (k == p) { m.decDepth(); return a[p]; }
            if (k < p) hi = p - 1; else lo = p + 1;
            m.decDepth();
        }
    }
}
