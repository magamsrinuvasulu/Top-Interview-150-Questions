class MergeSortedArray{
    public void merge(int[] nums1, int m, int[] nums2, int n) {
        int[] mergeArray=new int[m+n];
        int j=0;
        for(int i=0;i<m;i++){
            mergeArray[j]=nums1[i];
            j++;
        }
        for(int i=0;i<n;i++){
            mergeArray[j]=nums2[i];
            j++;
        }
        Arrays.sort(mergeArray);
        for(int i=0;i<mergeArray.length;i++){
            nums1[i]=mergeArray[i];
        }
    }
}