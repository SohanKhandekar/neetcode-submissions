class Solution {
    public static boolean hasDuplicate(int[] nums) {
        for (int i=0;i<nums.length;i++){
            int a = nums[i];
            for (int j=i+1;j<nums.length;j++){
                if (a==nums[j]) return true;
            }
        }

        return false;
    }

    public static void main(String[] args){
        int[] nums={12,10,13,11,15,17,38,40,45,50};
        boolean check = hasDuplicate(nums);
        System.out.println(check); 
    }
}