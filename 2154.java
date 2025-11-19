class Solution {
    public int findFinalValue(int[] nums, int og) {
        int fd = 1, n = nums.length,x=0;
        while(fd>0){
            fd = 0;
            for(int i = 0; i<n;i++){
                if(nums[i] == og){
                    og *= 2;
                    fd = 1;
                    break;
                }
            }
        }
    return og;
    }
}