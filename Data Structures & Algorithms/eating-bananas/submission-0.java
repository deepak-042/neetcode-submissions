class Solution {
    public int minEatingSpeed(int[] piles, int h) {
        int max = 0;
        int ans = Integer.MAX_VALUE;
        for(int i : piles){
            max = Math.max(max,i);
        }
        int l = 0;
        int r = max;
        while(l <= r){
            int mid = l + (r-l)/2;
            int totalhrs = 0;
            for(int i = 0; i < piles.length; i++){
                int hr = (int) Math.ceil((double) piles[i]/mid);
                totalhrs += hr;
                if(totalhrs > h) break;
            }
            if(totalhrs <= h){
                ans = Math.min(ans,mid);
                r = mid -1;
            }else{
                l = mid + 1;
            }
        }
        return ans;
    }
}
