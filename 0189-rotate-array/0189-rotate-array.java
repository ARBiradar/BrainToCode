import java.util.*;
import java.lang.*;
// class Solution {
//     public void rotate(int[] nums, int k) {
//         int i =0; int j= nums.length;
//         k = k%j;
//         arrayReverse(nums,0,j-1);
//         arrayReverse(nums,0,k-1);
//         arrayReverse(nums,k,nums.length-1);

        
//     }
//     public void arrayReverse(int[] ans, int i, int j){
        
//         while(i<j){
//             int temp = ans[i];
//             ans[i] = ans[j];
//             ans[j] = temp;
//             i++;
//             j--;
//         }
        
//     }
// }
/*
class Solution {
    public void rotate(int[] nums, int k) {
    
    k%=nums.length;
    if(k<0)
    {
        k+=nums.length;
    }
    reverse(nums,0,nums.length-1);
    reverse(nums,0,k-1);
    reverse(nums,k,nums.length-1);
    }
    
    private void reverse(int nums[] , int left , int right)
    {
        while(left < right)
        {
            int temp = nums[left];
            nums[left] = nums[right];
            nums[right] = temp;
            left++;
            right--;
        }
    }
    
}*/

class Solution {
    public void rotate(int[] nums, int k) 
    {
    //    List<Integer> list = new ArrayList<>();
    //     for (int num : nums) {
    //         list.add(num);
    //     }

    //     Collections.rotate(list, k);

    //     for (int i = 0; i < nums.length; i++) {
    //         nums[i] = list.get(i);
    //     }

        int n = nums.length;
        k %= n;
        if (k == 0) return;

        int[] tmp = new int[k];
        System.arraycopy(nums, n - k, tmp, 0, k);   
        System.arraycopy(nums, 0, nums, k, n - k);  
        System.arraycopy(tmp, 0, nums, 0, k); 

    }
}