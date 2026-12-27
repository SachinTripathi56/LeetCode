class Solution {
    public int countSubarrays(int[] nums, int k) {
        int n = nums.length;
        int count = 0, sum = 0, index = 0;
        int[] num = new int[n];

        HashMap<Integer, Integer> map = new HashMap<>();

        // Convert array into -1, 0 and 1
        for (int i = 0; i < n; i++) {
            if (nums[i] > k) {
                num[i] = 1;
            } else if (nums[i] == k) {
                num[i] = 0;
                index = i;
            } else {
                num[i] = -1;
            }
        }

        map.put(0, 1);

        // Traverse left from k
        for (int i = index - 1; i >= 0; i--) {
            sum += num[i];

            map.put(sum, map.getOrDefault(sum, 0) + 1);
        }

        sum = 0;

        // Traverse right from k
        for (int i = index; i < n; i++) {
            sum += num[i];

            count += map.getOrDefault(-sum, 0);
            count += map.getOrDefault(1 - sum, 0);
        }

        return count;
    }
}