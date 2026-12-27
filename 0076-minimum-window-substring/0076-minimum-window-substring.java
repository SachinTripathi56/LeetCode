class Solution {
    public String minWindow(String s, String t) {

        HashMap<Character, Integer> map = new HashMap<>();

        int l = 0, r = 0, count = 0;
        int minLen = Integer.MAX_VALUE;
        int start = -1;
        int n = s.length();

        // Store frequency of characters in t
        for (char ch : t.toCharArray()) {
            map.put(ch, map.getOrDefault(ch, 0) + 1);
        }

        while (r < n) {

            char ch = s.charAt(r);

            // Check if character is required
            if (map.getOrDefault(ch, 0) > 0) {
                count++;
            }

            map.put(ch, map.getOrDefault(ch, 0) - 1);

            // Shrink window when all characters are found
            while (count == t.length()) {

                if (r - l + 1 < minLen) {
                    minLen = r - l + 1;
                    start = l;
                }

                char left = s.charAt(l);

                map.put(left, map.get(left) + 1);

                if (map.get(left) > 0) {
                    count--;
                }

                l++;
            }

            r++;
        }

        return start == -1 ? "" : s.substring(start, start + minLen);
    }
}