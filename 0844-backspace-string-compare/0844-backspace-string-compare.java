
class Solution {
    public boolean backspaceCompare(String s, String t) {
        int i = s.length() - 1;
        int j = t.length() - 1;

        while (i >= 0 || j >= 0) {
            int a = 0, b = 0;

            while (i >= 0 && (a > 0 || s.charAt(i) == '#')) {
                if (s.charAt(i--) == '#') a++;
                else a--;
            }

            while (j >= 0 && (b > 0 || t.charAt(j) == '#')) {
                if (t.charAt(j--) == '#') b++;
                else b--;
            }

            if (i >= 0 && j >= 0 && s.charAt(i) == t.charAt(j)) {
                i--;
                j--;
            } else if (i >= 0 || j >= 0) {
                return false;
            }
        }

        return true;
    }
}
