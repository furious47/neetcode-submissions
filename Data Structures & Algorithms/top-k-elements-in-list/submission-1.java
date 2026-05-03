class Solution {
    public int[] topKFrequent(int[] nums, int k) {
        Map<Integer, Integer> frequencyCount = new HashMap<>();
        List<Integer>[] table = new ArrayList[nums.length + 1];

        for(int i = 0; i < table.length; i++) {
            table[i] = new ArrayList<Integer>();
        }

        for(int num : nums) {
            frequencyCount.put(num, frequencyCount.getOrDefault(num, 0) + 1);
        }

        for(Map.Entry<Integer, Integer> entry : frequencyCount.entrySet()) {
            table[entry.getValue()].add(entry.getKey());
        }



        int[] result = new int[k];
        int resultIdx = 0;

        for (int i = table.length - 1; i > 0; i--) {
            System.out.println(table[i]);
            for(int j : table[i]) {
                result[resultIdx++] = j;
                if (resultIdx == k) {
                    return result;
                }
            }
        }
        return result;
    }
}
