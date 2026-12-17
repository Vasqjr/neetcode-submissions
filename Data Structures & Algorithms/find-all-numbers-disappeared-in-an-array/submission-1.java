class Solution {
    public List<Integer> findDisappearedNumbers(int[] nums) {
        for(int n : nums){
            int i = Math.abs(n) - 1; //Set the index to the current number in nums - 1
            nums[i] = -1 * Math.abs(nums[i]); //Change the number at the index to a negative number
        }
        // If a number didn't appear in the array, it's index was never made negative

        List<Integer> missing = new ArrayList<>();
        for(int i = 0; i < nums.length; i++){
            if(nums[i] > 0){
                missing.add(i + 1);
            }
        }

        return missing;
    }
}