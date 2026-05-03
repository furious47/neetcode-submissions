class Solution {
    public int longestConsecutive(int[] nums) {
        Set<Integer> mem = new HashSet<>();

        if (nums.length == 0) return 0;

        for (int num : nums) {
            mem.add(num);
        }

        int longest = 0;

        for(int num : mem) {
            if (!mem.contains(num - 1)) {
                int length = 1;
                while (mem.contains(num + length)) {
                    length++;
                }
                longest = Math.max(longest, length);
            }
        }

        return longest;
        
    }
}
