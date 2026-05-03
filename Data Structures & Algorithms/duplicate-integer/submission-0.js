class Solution {
    /**
     * @param {number[]} nums
     * @return {boolean}
     */
    hasDuplicate(nums) {
        const numSet = new Set();
        for (let e of nums) {
            if (numSet.has(e)) return true;
            numSet.add(e)
        }
        return false;
        // let existArr = [];
        // let result = false;
        // for (let e of nums) {
        //     if (!existArr.includes(e)) {
        //         existArr.push(e)
        //     } else {
        //         result = true;
        //     }
        // }
       
        // return result;
    }
}
