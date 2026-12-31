class Solution {
    public int findCenter(int[][] edges) {
        List<List<Integer>> adj= new ArrayList<>();
        int n= edges.length;
         for(int i=0; i<=n+1; i++){
            adj.add(new ArrayList<>());
            
        }

        for(int []i: edges){
          
            adj.get(i[0]).add(i[1]);
  adj.get(i[1]).add(i[0]);
        }
        int t=0;
         for(List <Integer> l: adj){
            if(l.size()==n) return t;
            t++;
            
        }
        return -1;
    }
}