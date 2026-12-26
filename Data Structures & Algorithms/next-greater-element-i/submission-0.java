class Solution {
    public int[] nextGreaterElement(int[] nums1, int[] nums2) {
        //We canb have. a map

        HashMap<Integer,Integer> map = new HashMap<>();

        // from here we can get the index directly and than traverese after that
        for(int i=0;i<nums2.length;i++) {
            map.put(nums2[i],i);
        }

        int[] result = new int[nums1.length];
        Arrays.fill(result,-1);
        for(int i=0;i<nums1.length;i++) {
            int index = map.get(nums1[i]);
            int current = nums1[i];
            for(int j=index+1;j<nums2.length;j++) {
                if(nums2[j]>current) {
                    result[i] = nums2[j];
                    break;
                }
            }
        }

        return result;
    }
}