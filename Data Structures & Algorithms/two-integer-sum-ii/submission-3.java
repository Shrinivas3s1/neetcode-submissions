class Solution {
    public int[] twoSum(int[] numbers, int target) {
        
        int l = 0;
        int r = numbers.length-1;

        for(int i=0; i<numbers.length; i++){
             int rem = numbers[l] + numbers[r];
             if(rem >target){
                r--;
             } 
             else if(rem < target){
                l++;
             }
             else{
                return new int[]{l+1,r+1};
             } 
            
        }

        return new int[]{};
    }
}
