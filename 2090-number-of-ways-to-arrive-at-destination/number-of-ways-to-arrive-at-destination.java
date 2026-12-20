class Solution {
    public int countPaths(int n, int[][] roads) {

         List<List<int[]>> list = new ArrayList<>();

        for(int i=0;i<n;i++){
            list.add(new ArrayList<>());
        }

        for(int [] node :roads){

          int from=node[0];
          int to=node[1];
          int time=node[2];

          list.get(from).add(new int[]{to,time});
          list.get(to).add(new int[]{from, time});
        }

        PriorityQueue<long[]> pq = new PriorityQueue<>(
    (a, b) -> Long.compare(a[1], b[1])
);

pq.add(new long[]{0, 0});

        long[] timee = new long[n];
Arrays.fill(timee, Long.MAX_VALUE);
        int [] ways= new int[n];
        
           Arrays.fill(ways, 0);
        
        timee[0]=0;
        ways[0]=1;

        while(!pq.isEmpty()){

            long MOD = 1_000_000_007L;
            long curr[]= pq.poll();
            int node=(int) curr[0];
            long time=curr[1];


            if(time>timee[node]){
                continue;
            }

            for(int[] neighbour:list.get(node)){
               int ngh=neighbour[0];
               int t=neighbour[1];

               long t_total=time+t;

               if(t_total==timee[ngh]){
                ways[ngh] = (int)((ways[ngh] + (long)ways[node]) % MOD);
               }

               else if(t_total<timee[ngh]){
                
                ways[ngh] = ways[node];
                timee[ngh]=t_total;
                pq.add(new long[]{ngh, t_total});
               }
            }
        }
        
        return ways[n - 1];
    }
}