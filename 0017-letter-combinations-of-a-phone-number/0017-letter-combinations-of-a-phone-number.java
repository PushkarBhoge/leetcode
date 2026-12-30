
import java.util.*;

class Solution {
    public List<String> letterCombinations(String digits) {
        List<String> ans = new ArrayList<>();

        if (digits.length() == 0) return ans;

        String[] map = {
            "", "", "abc", "def", "ghi", "jkl",
            "mno", "pqrs", "tuv", "wxyz"
        };

        solve(digits, 0, "", map, ans);

        return ans;
    }

    void solve(String digits, int index, String s,
               String[] map, List<String> ans) {

        if (index == digits.length()) {
            ans.add(s);
            return;
        }

        String letters = map[digits.charAt(index) - '0'];

        for (char c : letters.toCharArray()) {
            solve(digits, index + 1, s + c, map, ans);
        }
    }
}
