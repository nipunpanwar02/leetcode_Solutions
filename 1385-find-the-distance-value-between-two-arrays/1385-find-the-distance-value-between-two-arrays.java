class Solution {
    public int findTheDistanceValue(int[] arr1, int[] arr2, int d) {
        Arrays.sort(arr2);
        int count = 0;
        
        for(int i=0;i<arr1.length;i++){
            int low = 0;
            int high = arr2.length;
            while(low < high){
                int mid = low + (high - low)/2;
                if(arr2[mid]>=arr1[i]){
                    high = mid;
                }
                else{
                    low = mid+1;
                }
            }
            int diff = Integer.MAX_VALUE;
            if(low>0){
                diff = Math.min(diff,Math.abs(arr1[i]-arr2[low-1]));
            }
            if(low < arr2.length){
                diff = Math.min(diff,Math.abs(arr1[i]-arr2[low]));
            }
            if(diff > d){
                count++;
            }
        }
        return count;
    }
}