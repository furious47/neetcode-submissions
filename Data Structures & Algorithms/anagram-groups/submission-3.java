class Solution {
    public List<List<String>> groupAnagrams(String[] strs) {
        List<List<String>> result = new ArrayList();
        Map<String, List<String>> seen = new HashMap<>();

        for (int i=0; i<strs.length; i++) {
            String str = strs[i];
            char[] charArr = str.toCharArray();
            Arrays.sort(charArr);

            seen.computeIfAbsent(new String(charArr),
             k -> new ArrayList<String>()).add(str);

        }
        return new ArrayList<>(seen.values());
    }
}
