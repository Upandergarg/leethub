class Solution {

    public int minLights(int[] l) {

        int n = l.length;
        int[] dif = new int[n+1];
        for (int i = 0; i < n; i++) {

            if (l[i] > 0) {
                int s = Math.max(0, i - l[i]);
                int e = Math.min(n - 1, i + l[i]);
                dif[s] += 1;
                dif[e+1] -= 1;

            }
        }
        int c = 0;
        int active = 0;

        for (int i = 0; i < n; i++) {
            active += dif[i];
            if (active == 0) {
                c++;
                if (i + 1 < n)
                    active += dif[i + 1];
                if (i + 2 < n)
                    active += dif[i + 2];
                i += 2;
            }

        }
        return c;
    }
}