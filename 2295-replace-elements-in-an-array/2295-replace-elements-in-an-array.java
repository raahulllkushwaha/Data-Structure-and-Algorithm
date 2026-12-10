class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        Map<Integer, Integer> map = new HashMap<>();
        for(int i = 0; i < nums.length; i++){
            map.put(nums[i], i);
        }
        for(int i = 0; i < operations.length; i++){
            int k = map.get(operations[i][0]);
            map.remove(operations[i][0]);
            nums[k] = operations[i][1];
            map.put(operations[i][1], k);
        }
        return nums;
    }
}