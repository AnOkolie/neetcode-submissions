class Solution {
    List<List<Integer>> res;
    public List<List<Integer>> permute(int[] nums) {
        res = new ArrayList<>();
        Set<Integer> seen = new HashSet<>();
        recurse(nums,seen,new ArrayList<>());
        return res;
    }
    private void recurse(int[]nums,Set<Integer> seen,ArrayList<Integer> list){
        if(list.size() == nums.length){
            res.add(new ArrayList<>(list));
            return;
        }
        for(int i=0; i<nums.length;i++){
            if(seen.contains(i)) continue;
            seen.add(i);
            list.add(nums[i]);
            recurse(nums,seen,list);
            seen.remove(i);
            list.remove(list.size()-1);
        }
    }
}
