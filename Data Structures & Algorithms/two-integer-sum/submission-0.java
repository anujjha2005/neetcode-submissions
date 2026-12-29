class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer> map=new HashMap<>();
        int i=0;
        for(int x:nums)
        {
            if(map.containsKey(target-x)) return new int[] {map.get(target-x),i};
            map.put(x,i);
            i++;
        }return new int[] {};
    }
}
