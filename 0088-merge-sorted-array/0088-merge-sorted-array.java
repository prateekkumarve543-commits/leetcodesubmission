class Solution {
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int i = 0;
        int j= 0;
        int k = 0;
        int[] resu=new int[m+n];
        while(i<m && j<n){
            if(nums1[i]<=nums2[j]){
                resu[k]=nums1[i];
                k++;
                i++;
            }
            else{
                resu[k]=nums2[j];
                k++;
                j++;
            }
        }
        while(i<m){
            resu[k]=nums1[i];
            k++;
            i++;
        }
        while(j<n){
            resu[k]=nums2[j];
            k++;
            j++;
        }
        for(int x=0;x<m+n;x++){
            nums1[x]=resu[x];
        }
        
    }
}