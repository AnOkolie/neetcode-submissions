class Solution {
    private List<List<Integer>> res;
    public List<List<Integer>> combinationSum2(int[] candidates, int target) {
        Arrays.sort(candidates);
        res = new ArrayList<>();
        recurse(candidates,target,0,0,new ArrayList<>());
        return res;
    }
    public void recurse(int[]arr, int target, int ind, int sum, ArrayList<Integer> list){
        if(sum >= target){
            if(sum == target){
            res.add(new ArrayList<>(list));
        }
            return;
        }
        for(int i=ind; i<arr.length;i++){
            sum += arr[i];
            list.add(arr[i]);
            recurse(arr,target,i+1,sum,list);
            sum -= arr[i];
            list.remove(list.size()-1);
            while(i+1 < arr.length && arr[i] == arr[i+1]){
                i++;
            }
        }
    }
}
