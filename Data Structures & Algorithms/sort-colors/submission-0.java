class Solution {
    public void sortColors(int[] nums) {
        int redCount = 0;
        int whiteCount = 0;
        int blueCount = 0;

        for(int i = 0; i < nums.length; i++){
            if(nums[i] == 0){
                redCount++;
            }else if(nums[i] == 1){
                whiteCount++;
            }else{
                blueCount++;
            }
        }
        for(int i = 0; i<nums.length; i++){
            if(redCount != 0){
                nums[i] = 0;
                redCount--;
                continue;
            }if(whiteCount != 0){
                nums[i] = 1;
                whiteCount--;
                continue;
            }if(blueCount != 0){
                nums[i] = 2;
            }
        }
    }
}