class Solution {
    public int maxFrequencyElements(int[] nums) {
        HashMap<Integer,Integer>mpp=new HashMap<>();
        int max=0;
        int s=0;
        for(int i=0;i<nums.length;i++){
            
            mpp.put(nums[i],mpp.getOrDefault(nums[i],0)+1);
            max=Math.max(max,mpp.get(nums[i]));

        }
        for(int freq: mpp.values()){
            if(freq==max){
                s+=freq;
            }
        }
        return s;


        }
    
}