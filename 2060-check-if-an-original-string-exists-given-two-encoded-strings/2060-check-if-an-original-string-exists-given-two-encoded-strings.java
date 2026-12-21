import java.util.HashMap;
import java.util.Map;

class Solution {
    private String s1;
    private String s2;
    private Map<String, Boolean> memo;

    public boolean possiblyEquals(String s1, String s2) {
        this.s1 = s1;
        this.s2 = s2;
        this.memo = new HashMap<>();
        return dfs(0, 0, 0);
    }

    private boolean dfs(int i, int j, int diff) {
        if (i == s1.length() && j == s2.length()) {
            return diff == 0;
        }
        String key = i + "," + j + "," + diff;
        Boolean cached = memo.get(key);
        if (cached != null) {
            return cached;
        }
        boolean result = false;
        if (i < s1.length() && Character.isDigit(s1.charAt(i))) {
            int num = 0;
            for (int k = i; k < s1.length() && Character.isDigit(s1.charAt(k)); k++) {
                num = num * 10 + (s1.charAt(k) - '0');
                if (num > 1000) {
                    break;
                }
                if (dfs(k + 1, j, diff + num)) {
                    result = true;
                    break;
                }
            }
        } else if (j < s2.length() && Character.isDigit(s2.charAt(j))) {
            int num = 0;
            for (int k = j; k < s2.length() && Character.isDigit(s2.charAt(k)); k++) {
                num = num * 10 + (s2.charAt(k) - '0');
                if (num > 1000) {
                    break;
                }
                if (dfs(i, k + 1, diff - num)) {
                    result = true;
                    break;
                }
            }
        } else if (diff > 0) {
            result = j < s2.length() && dfs(i, j + 1, diff - 1);
        } else if (diff < 0) {
            result = i < s1.length() && dfs(i + 1, j, diff + 1);
        } else {
            result = i < s1.length() && j < s2.length()
                && s1.charAt(i) == s2.charAt(j)
                && dfs(i + 1, j + 1, 0);
        }
        memo.put(key, result);
        return result;
    }
}
