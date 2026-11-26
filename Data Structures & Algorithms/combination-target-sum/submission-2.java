class Solution {
    private List<List<Integer>> res;
    public List<List<Integer>> combinationSum(int[] nums, int target) {
        res = new ArrayList<>();
        Arrays.sort(nums);
        recurse(nums,target,new ArrayList<>(),0,0);
        return res;
    }
    private void recurse(int[]nums,int target, ArrayList<Integer> list, int sum, int ind){
        if(sum > target){
            return;
        }
       if(sum == target){
            res.add(new ArrayList<>(list));
            return;
       }
       for(int i=ind; i<nums.length; i++){
            list.add(nums[i]);
            sum += nums[i];
            recurse(nums,target,list,sum,i);
            sum -= nums[i];
            list.remove(list.size()-1);
            if(sum + nums[i] > target) break;
       }
    }
}
