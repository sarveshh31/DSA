class Solution {
    public int longestBalanced(int[] nums) {
        int n = nums.length;
        int[] arr = nums;
        int maxl = 0;
        for(int i=0; i<n; i++){
            Set<Integer> even = new HashSet<>();
            Set<Integer> odd = new HashSet<>();

            for(int j=i; j<n; j++){
                int curr = arr[j];

                if(curr%2 == 0){
                    even.add(curr);
                }else{
                    odd.add(curr);
                }
                if(even.size() == odd.size()){
                    int currl = j-i+1;
                    if(currl > maxl){
                        maxl = currl;
                    }
                }
            }
        }
        return maxl;
    }
}