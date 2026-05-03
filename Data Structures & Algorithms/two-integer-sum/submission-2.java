// import java.util.HashMap;

class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer, Integer> hm = new HashMap<>();
        
        for(int i = 0; i < nums.length; i++) {
            int comp = target - nums[i];
            if(hm.containsKey(comp)) {
                int compIdx = hm.get(comp);
                return new int[]{compIdx, i};
            } else {
                hm.put(nums[i], i);
            }
        }
        return new int[]{};
    }
}
