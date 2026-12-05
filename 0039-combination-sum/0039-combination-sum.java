class Solution {
    public List<List<Integer>> combinationSum(int[] candidates, int target) {
       List<List<Integer>> res = new ArrayList<>();
       helper(candidates,target,0,new ArrayList<>(),res);
       return res; 
    }
    static void helper(int[] arr,int t,int index,List<Integer> temp,List<List<Integer>> res){
        if(t==0){
            res.add(new ArrayList<>(temp));
            return;
        }
        if(index==arr.length || t<0){
            return;
        }
        temp.add(arr[index]);
        helper(arr,t-arr[index],index,temp,res);
        temp.remove(temp.size()-1);
        helper(arr,t,index+1,temp,res);
    }
}