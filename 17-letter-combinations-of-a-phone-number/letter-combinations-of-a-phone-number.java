class Solution {
    public List<String> letterCombinations(String digits) {
        LinkedList<String> result = new LinkedList<>();
        if (digits == null || digits.isEmpty()) {
            return result;
        }
        String[] keypad = {"", "", "abc", "def", "ghi", "jkl", "mno", "pqrs", "tuv", "wxyz"};
        result.add("");
        for (int i = 0; i < digits.length(); i++) {
            String letters = keypad[digits.charAt(i) - '0'];
            while (result.peek().length() == i) {
                String prefix = result.poll();
                for (char c : letters.toCharArray()) {
                    result.add(prefix + c);
                }
            }
        }

        return result;
    }
}