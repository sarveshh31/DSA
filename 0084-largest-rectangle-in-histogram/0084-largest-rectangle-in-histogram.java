class Solution {
    public int largestRectangleArea(int[] arr) {
        Stack<Integer> st = new Stack<>();
        int maxArea = 0;
        int n = arr.length;

        for(int i=0; i<n; i++){
            while(!st.isEmpty() && arr[st.peek()] > arr[i]){
                int element = st.peek();
                st.pop();

                int nse = i;
                
                int pse;
                if(st.isEmpty()){
                    pse = -1;
                }else{
                    pse = st.peek();
                }

                int area = arr[element] * (nse - pse - 1);

                maxArea = Math.max(area, maxArea);
            }
            st.push(i);
        }
        while(!st.isEmpty()){
            int nse = n;
            
            int element = st.peek();
            st.pop();

            int pse;
            if(st.isEmpty()){
                pse = -1;
            }else{
                pse = st.peek();
            }

            int area = arr[element] * (nse - pse - 1);
            maxArea = Math.max(area, maxArea);
        }
        return maxArea;
    }
}