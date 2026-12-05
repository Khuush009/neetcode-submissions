class Solution {
    public int[] productExceptSelf(int[] nums) {
        int[] productArr = new int[nums.length];
        int product = 1;
        int zeroCount = 0;

        for(int i : nums){
            if(i == 0){
                zeroCount++;
            }else{
                product *= i;
            }
        }

        //for more than one zero
        if(zeroCount > 1){
            return productArr;
        }

        //for one zero
        if(zeroCount == 1){
            for(int i = 0; i<nums.length; i++){
                if(nums[i] == 0){
                    productArr[i] = product;
                }
            }
            return productArr;
        }

        //for non zero value
        for(int i = 0; i<nums.length; i++){
            productArr[i] = product/nums[i];
        }

        return productArr;
    }
}  
