class Solution {
    private List<List<Integer>> res = new ArrayList<>();
    public List<List<Integer>> subsets(int[] nums) {
        Set<Integer> seen = new HashSet<>();
        int n = nums.length;
        recurse(nums, new ArrayList<>(), seen,0);
        return res;
    }
    private void recurse(int[] nums, List<Integer> curr, Set<Integer> seen, int start) {
        res.add(new ArrayList<>(curr));
        if (seen.size() == nums.length) {
            return;
        }
        for(int i=start; i<nums.length; i++){
            if(seen.contains(i)) continue;
            seen.add(i);
            curr.add(nums[i]);
            recurse(nums,curr,seen,i);
            seen.remove(i);
            curr.remove(curr.size()-1);
        }
    }
}
