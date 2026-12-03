class Solution {
    public int heightChecker(int[] heights) {
        int[] ex= heights.clone();
        Arrays.sort(ex);

        int count =0;
        for(int i=0; i<heights.length; i++){
            if(ex[i]!=heights[i]){
                count++;
            }
        }
        return count;
    }
}