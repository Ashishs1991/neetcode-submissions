class Solution {
    int N;
    public int numDecodings(String s) {
        //So there will be 2 decisons we have to take
        N = s.length();
        Integer[] memo = new Integer[N+1];
        return helper(s,0,memo);       
    }

    public int helper(String s,int index,Integer[] memo) {
        if(index==N) {
            return 1;
        }
        if(s.charAt(index)=='0') return 0;
        // go and find the final outcomes using 1 character
        if(memo[index]!=null) return memo[index];

        int res = helper(s,index+1,memo);

        if(index<s.length()-1) {
            if(s.charAt(index)=='1' || (s.charAt(index)== '2' && s.charAt(index+1)<'7')) {
                res+=helper(s,index+2,memo);
            }
        }

        return memo[index] = res;
    }
}
