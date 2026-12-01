class Solution {
    public int missingNumber(int[] nums) {
        // Arrays.sort(nums);

        // for(int i = 0; i < nums.length; i++){
        //     if(i != nums[i]){
        //         return i;
        //     }
        // }

        // return nums.length;
        Set<Integer> set = new HashSet<>();
        for(Integer i : nums){
            set.add(i);
        }

        for(int i = 0; i < nums.length; i++){
            if(!set.contains(i)){
                return i;
            }
        }

        return nums.length;
    }
}
