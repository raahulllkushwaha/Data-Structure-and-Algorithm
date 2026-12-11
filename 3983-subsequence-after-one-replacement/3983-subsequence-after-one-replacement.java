class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int m = s.length();
        int n = t.length();
        if (m > n) {
            return false;
        }
        int[] pref = new int[m];
        Arrays.fill(pref, n);
        int j = 0;
        for (int i = 0; i < m && j < n; ) {
            if (s.charAt(i) == t.charAt(j)) {
                pref[i] = j;
                i++;
            }
            j++;
        }
        if (pref[m - 1] < n) {
            return true;
        }
        int[] suff = new int[m];
        Arrays.fill(suff, -1);
        j = n - 1;
        for (int i = m - 1; i >= 0 && j >= 0; ) {
            if (s.charAt(i) == t.charAt(j)) {
                suff[i] = j;
                i--;
            }
            j--;
        }
        for (int i = 0; i < m; i++) {
            int leftEnd = (i == 0) ? -1 : pref[i - 1];
            int rightStart = (i == m - 1) ? n : suff[i + 1];
            if (leftEnd < n && rightStart > -1 && leftEnd + 1 < rightStart) {
                return true;
            }
        }
        return false;
    }
}
