class Solution {
    public String minWindow(String s, String t) {
        if (s == null || t == null || s.length() < t.length()) {
            return "";
        }

        // Frequency array for ASCII characters required by t
        int[] need = new int[128];
        for (char c : t.toCharArray()) {
            need[c]++;
        }

        char[] sChars = s.toCharArray();
        int left = 0;
        int missing = t.length(); // Total characters still needed to form a valid window
        int minLen = Integer.MAX_VALUE;
        int minStart = 0;

        // 1. Expand the window with 'right'
        for (int right = 0; right < sChars.length; right++) {
            char rightChar = sChars[right];

            // If this character was still needed (count > 0), decrease 'missing'
            if (need[rightChar] > 0) {
                missing--;
            }
            // Decrement its count (characters not in t will go negative)
            need[rightChar]--;

            // 2. Once all characters of t are inside the window, shrink from 'left'
            while (missing == 0) {
                // Update minimum window if current window is smaller
                int currentLen = right - left + 1;
                if (currentLen < minLen) {
                    minLen = currentLen;
                    minStart = left;
                }

                // Remove sChars[left] from the window
                char leftChar = sChars[left];
                need[leftChar]++;

                // If need[leftChar] becomes > 0, we just dropped a required character
                if (need[leftChar] > 0) {
                    missing++;
                }
                left++;
            }
        }

        return minLen == Integer.MAX_VALUE ? "" : s.substring(minStart, minStart + minLen);
    }
}
