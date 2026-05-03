class Solution {
    public boolean isAnagram(String s, String t) {

        if (s.length() != t.length()) return false;

        int[] table = new int[26];

        int n = s.length();

        for (int i = 0; i<n;i++) {
            table[s.charAt(i) - 'a']++;
            table[t.charAt(i) - 'a']--;
        }

        for (int val : table) {
            if (val != 0) return false;
        }

        return true;



        // if (s.length() != t.length()) return false;
        // char[] a = s.toCharArray();
        // char[] b = t.toCharArray();

        // Arrays.sort(a);
        // Arrays.sort(b);

        // return Arrays.equals(a, b);
    }
}
