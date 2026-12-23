class Solution {
    public String longestCommonPrefix(String[] s) {
        StringBuilder sb = new StringBuilder(s[0]);

        for (int i = 1; i < s.length; i++) {
            int limit = Math.min(sb.length(), s[i].length());
            int j = 0;

            while (j < limit && s[i].charAt(j) == sb.charAt(j)) {
                j++;
            }

            sb.delete(j, sb.length());

            if (sb.length() == 0) {
                return "";
            }
        }

        return sb.toString();
    }
}