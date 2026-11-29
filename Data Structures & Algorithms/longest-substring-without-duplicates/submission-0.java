class Solution {
    public int lengthOfLongestSubstring(String s) {
        Set<Character> prevChars = new HashSet<>();
        int start = 0;
        int maxLength = 0;
        for (int end = 0; end < s.length(); end++) {
            Character current = s.charAt(end);
            while (prevChars.contains(current)) {
                prevChars.remove(s.charAt(start));
                start++;
            }
            prevChars.add(current);
            maxLength = Math.max(maxLength, end - start + 1);
        }
        return maxLength;
    }
}
