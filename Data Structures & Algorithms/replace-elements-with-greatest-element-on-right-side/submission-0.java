class Solution {
    public int[] replaceElements(int[] arr) {
        int size=arr.length;
        if(size==1) {
            arr[0] = -1;
            return arr;
        }
        int cH = arr[size-1];
        arr[size-1] = -1;
        for (int i = size-2; i >=0; i--) {
            int temp =arr[i];
            arr[i] = cH;
            if (temp > cH) {
                cH =temp;
            }
            
            
        }
        return arr;
    }
}