class Solution {
    public boolean isPrefixString(String s, String[] words) {
        int i = 0;
        int n = s.length();

        for (String w : words) {
            for (char ch : w.toCharArray()) {
                if (i < n && s.charAt(i) == ch) {
                    i++;
                } else return false;
            }
            if (i == n) return true;
        }
        return i == n;
    }
}