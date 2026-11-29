class Solution {
    public int characterReplacement(String s, int k) {
        int[] count = new int[26];
        int start = 0;
        int maxFrequency = 0;
        int maxValue = 0;
        for (int end = 0; end < s.length(); end++) {
            Character current = s.charAt(end);
            count[current - 'A']++;
            maxFrequency = Math.max(count[current - 'A'], maxFrequency);
            while ((end - start + 1) - maxFrequency > k) {
                count[s.charAt(start) - 'A']--;
                start++;
            }
            maxValue = Math.max(maxValue, end - start + 1);
        }
        return maxValue;
    }
}
