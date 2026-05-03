class Solution {
    /**
     * @param {string} s
     * @param {string} t
     * @return {boolean}
     */
    isAnagram(s, t) {
        if (s.length != t.length) return false;
        
        const hashS = {};
        const hashT = {};

        for (let i = 0; i < s.length; i++) {
            typeof(hashS[s[i]]) == 'undefined' ? hashS[s[i]] = 0 : hashS[s[i]] = hashS[s[i]] + 1
            typeof(hashT[t[i]]) == 'undefined' ? hashT[t[i]] = 0 : hashT[t[i]] = hashT[t[i]] + 1
        }

        for (let e in hashS) {
            if (hashS[e] != hashT[e]) return false;
        }
        return true;
    }
}
