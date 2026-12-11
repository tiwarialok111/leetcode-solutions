class Solution {
    public boolean canMakeSubsequence(String s, String t) {
        int n = s.length();
        int m = t.length();

        if (n > m) return false;

        int i = 0, j = 0;

        for (int k = 0; k < m; k++) {
            char ch = t.charAt(k);

            if (j < n && s.charAt(j) == ch) {
                j++;
            }

            j = Math.max(j, i + 1);

            if (i < n && s.charAt(i) == ch) {
                i++;
            }

            if (j == n) return true;
        }

        return false;
    }
}