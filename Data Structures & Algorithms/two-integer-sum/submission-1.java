// import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();

        int[] result = new int[2];
        
        for(int i = 0; i < nums.length; i++) {
            int val = nums[i];
            int diff = target - val;
            if(hm.containsKey(diff)) {
                int diffIdx = hm.get(diff);
                result[0] = diffIdx;
                result[1] = i;
                return result;
            } else {
                hm.put(val, i);
            }
        }
        return new int[]{};
    }
}
