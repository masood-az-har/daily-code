class Solution {
    public int[] arrayChange(int[] nums, int[][] operations) {
        HashMap<Integer,Integer> m = new HashMap<>();
        for(int i=0;i<nums.length;i++){
            m.put(nums[i],i);
        }
        for(int i=0;i<operations.length;i++){
            int value = operations[i][0];
            if(m.containsKey(value)){
                int index = m.get(value);
                nums[index] = operations[i][1];
                m.put(operations[i][1],index);
            }
        }
        return nums;

    }
}