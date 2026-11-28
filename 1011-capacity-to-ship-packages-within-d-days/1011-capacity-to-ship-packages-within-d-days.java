class Solution {
    public int find(int[] nums,int mid){
        int lead=0;
        int day=1;
        for (int i=0;i<nums.length;i++){
            if (lead+nums[i]>mid){
                day++;
                lead=nums[i];
            }else{
                lead+=nums[i];
            }
        }

        return day;
    }

    public int shipWithinDays(int[] arr, int days) {
        int max=0;
        int sum=0;
        for (int i=0;i<arr.length;i++){
            max=Math.max(max,arr[i]);
            sum+=arr[i];
        }

        int low=max;
        int high=sum;
        int ans=-1;
        while (low<=high){
            int mid=low+(high-low)/2;
            int day=find(arr,mid);

            if (day<=days){
                ans=mid;
                high=mid-1;
            }else{
                low=mid+1;
            }
        }

        return ans;
    }
}