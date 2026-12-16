class Solution {
    public List<Integer> majorityElement(int[] nums) {
        List<Integer> ans = new ArrayList<>();
        int a = nums.length / 3;
        Arrays.sort(nums);
        
        int count = 1;
        for (int i = 1; i < nums.length; i++) {

         if (nums[i - 1] == nums[i]) {
                count++;
            } 
        else {
                if (count > a) {
                    ans.add(nums[i - 1]);
                }
                count = 1;
            }
        }
        if (count > a) {
            ans.add(nums[nums.length - 1]);
        }
        
        return ans;
    }
}