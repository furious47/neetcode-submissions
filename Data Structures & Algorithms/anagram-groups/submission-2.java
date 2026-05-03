class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {

        List<List<String>> result = new ArrayList();
        Map<String, Integer> seen = new HashMap<>();
        
        for (int i=0; i<strs.length; i++) {
            String str = strs[i];
            char[] charArr = str.toCharArray();
            Arrays.sort(charArr);
            String sortedStr = new String(charArr);

            if (seen.containsKey(sortedStr)) {
                result.get(seen.get(sortedStr)).add(str);
            } else {
                List<String> newGroup = new ArrayList<>();
                newGroup.add(str);
                result.add(newGroup);
                seen.put(sortedStr, result.size() - 1);
            }
        }
        System.out.println(result);
        return result;
    }
}
