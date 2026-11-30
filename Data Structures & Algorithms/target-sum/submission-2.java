class Solution {
    Map<String,Integer> map;
    public int findTargetSumWays(int[] nums, int target) {
        map = new HashMap<>();
        return recurse(nums,target,0,0);
    }
    public int recurse(int[] nums, int target, int ind, int sum){
        String key = ind + ","+sum;
        if(map.containsKey(key)){
            return map.get(key);
        }
        if(ind == nums.length){
            if(sum == target){
                return 1;
            }
            return 0;
        }
        int num = nums[ind]+sum;
        int opp = (nums[ind]*-1)+sum;
        map.put(key,recurse(nums,target,ind+1,num) + recurse(nums,target,ind+1,opp));
        return map.get(key);
    }
}
