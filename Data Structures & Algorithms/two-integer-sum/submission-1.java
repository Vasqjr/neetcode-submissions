class Solution {
    public int[] twoSum(int[] nums, int target) {
        Map<Integer, Integer> map = new HashMap<>();

        for(int i = 0; i < nums.length; i++){
            //My attempt
            // map.put(nums[i], i);

            // if(map.containsKey(target - nums[i]) && target - nums[i] != nums[i]){
            //     return new int[]{map.get(target - nums[i]), map.get(nums[i])};
            // }
            int diff = target - nums[i];
            if(map.containsKey(diff)){
                return new int[]{map.get(diff), i};
            }
            map.put(nums[i], i);
        }

        return null;
    }
}
