/*Brute Force
Tc-O(n^2)   and sc-O(1)  */
  class Solution {
    public int[] twoSum(int[] nums, int target) {
        int arr[]=new int[2];
        int n=nums.length;
        for(int i=0;i<n;i++){
            for(int j=i+1;j<n;j++){
                if(nums[i]+nums[j]==target){
                    arr[0]=i;
                    arr[1]=j;
                }
            }
        }
        return arr;
    }
}

/*Optimal
TC-O(n)
SC-O(n)
*/



class Solution {
    public int[] twoSum(int[] nums, int target) {
        HashMap<Integer,Integer>map=new HashMap<>();
        int n=nums.length;
        map.put(nums[0],0);
        int arr[]=new int[2];
        for(int i=1;i<n;i++){
            int k=target-nums[i];
            if(map.containsKey(k)){
                arr[0]=map.get(k);
                arr[1]=i;
                break;
            }
            map.put(nums[i],i);
        }
        return arr;
    }
}
