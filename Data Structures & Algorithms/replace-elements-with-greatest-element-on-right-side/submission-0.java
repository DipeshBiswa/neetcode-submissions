class Solution {
    public int[] replaceElements(int[] arr) {
        int greatest;
        for(int i =0 ; i < arr.length; i++){
            int val = arr[i];
            if(i+1 > arr.length -1){
                greatest = arr[i];
            }else{
                greatest = arr[i+1];
            }
            for(int j = i+1; j<arr.length; j++){
                if(arr[j] > greatest){
                    greatest = arr[j];
                }
            }
            arr[i] = greatest;
        }
        arr[arr.length-1] = -1;
        return arr;
    }
}