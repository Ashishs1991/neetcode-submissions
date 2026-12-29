class Solution {
    public boolean wordBreak(String s, List<String> wordDict) {
        Set<String> set = new HashSet<>();

        for(String st: wordDict) {
            set.add(st);
        }

        Boolean[] memo = new Boolean[s.length()+1];
        return helper(s,0,set,memo);
    }

    public boolean helper(String s,int index,Set<String> set, Boolean[] memo) {
        if(index == s.length()) {
            return true;
        }

        if(memo[index]!=null) return memo[index];

        for(int i= index+1;i<=s.length();i++) {
            String word = s.substring(index,i);
            if(set.contains(word)) {
                if(helper(s,i,set,memo)){
                    return memo[index]= true;
                }
            }
        }

        return memo[index] =false;
    }
}
 