class Solution {
    public int characterReplacement(String s, int k) {
        char[] chars = s.toCharArray();
        int[] count = new int[26];
        int start = 0;
        int maxFreq = 0;
        for (int end = 0; end < chars.length; end++) {
            maxFreq = Math.max(maxFreq, ++count[chars[end] - 'A']);
            if (end - start + 1 - maxFreq > k) {
                count[chars[start] - 'A']--;
                start++;
            }
        }
        return chars.length - start;
    }
}
