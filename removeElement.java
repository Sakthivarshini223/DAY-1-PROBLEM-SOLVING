class Solution {
    static int removeElement(int[] nums, int val) {

         int i=0;
    for(int j=0;j<nums.length;j++){ 
        if(nums[j]!=val){
             nums[i]=nums[j];
              i++; 
        }
    } 
    
    return i;
    }
    public static void main(String args[]){
        int[] arr={2,3,4,8,9,5,7};
        int n=5;
        System.out.println(removeElement(arr,n));
    }
}