class Solution {
    public int findChampion(int n, int[][] edges) {
        int[] ingress = new int[n];
        int[] egress = new int[n];

        for(int[] edge: edges) {
            int u = edge[0];
            int v = edge[1];

            ingress[v]++;
            egress[u]++;
        }

        // System.out.println(Arrays.toString(ingress));
        // System.out.println(Arrays.toString(egress));
        int res = 0;
        int count =0;
        for(int i =0;i<n;i++) {
            if(ingress[i]==0) {
                res = i;
                count++;
            }
        }

        return count==1 ? res : -1;
    }
}
