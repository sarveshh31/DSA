class Solution {
    static int[] reverse(int[] arr, int low, int high){
        while(low < high){
            int temp = arr[low];
            arr[low] = arr[high];
            arr[high] = temp;
            low += 1;
            high -= 1;
        }
        return arr;
    }
    public void rotate(int[] nums, int k) {
        int n = nums.length;
        k %= n;
        
        if(nums == null){
            return;
        }
        if(n == 0){
            return;
        }
        if(k == 0){
            return;
        }

        reverse(nums, 0, n-1);
        reverse(nums, 0, k-1);
        reverse(nums, k, n-1);
    }
}