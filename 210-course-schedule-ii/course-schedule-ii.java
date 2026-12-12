class Solution {
    public int[] findOrder(int numCourses, int[][] prerequisites) {
         List <List<Integer>> newAdj= new ArrayList<>();
       for(int i=0;i<numCourses;i++){
        newAdj.add(new ArrayList<>());
       }
       
    for(int[] edge : prerequisites) {
    int a = edge[0];
    int b = edge[1];

    newAdj.get(b).add(a);
}
       
    int [] inDegree=new int[numCourses];
    for(int i=0;i<numCourses;i++){
        inDegree[i]=0;
    }
    for(int i=0;i<numCourses;i++){
        for(int node:newAdj.get(i)){
           inDegree[node]++;
        }
    }
   List <Integer> ans= new ArrayList<>();
    
    Queue<Integer>q=new LinkedList<>();
    for(int i=0;i<numCourses;i++){
        if(inDegree[i]==0){
            q.add(i);
        }
    }
    int count=0;
    while(!q.isEmpty()){
        int val=q.poll();
        ans.add(val);
        count++;
        for(int neighbour:newAdj.get(val)){
            inDegree[neighbour]--;
            if(inDegree[neighbour]==0){
                q.add(neighbour);
            }
        }
        
    }
   
    int size=ans.size();
     int [] result= new int[size];
    for(int i=0;i<size;i++){
        result[i]=ans.get(i);
    }
   if (count==numCourses){
    return result;
   }
   return new int[0];
    }
}