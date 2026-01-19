import java.util.PriorityQueue;

public class connecting {
    static class Edge implements Comparable<Edge>{
        int dest;
        int cost;

        public Edge(int d,int cost){
            this.dest=d;
            this.cost=cost;
        }
        @Override
        public int compareTo(Edge e2){
            return this.cost- e2.cost;
        }
    }
    public static int connections(int cities[][]){
        PriorityQueue<Edge> pq=new PriorityQueue<>();
        boolean vis[]=new boolean[cities.length];
        pq.add(new Edge(0,0));
        int finalCost=0;
        while(!pq.isEmpty()){
            Edge curr=pq.remove();
            if(!vis[curr.dest]){
                vis[curr.dest]=true;
                finalCost+=curr.cost;
                for(int i=0; i<cities.length; i++){
                    if(cities[curr.dest][i]!=0){
                        pq.add(new Edge(i, cities[curr.dest][i]));
                    }
                }
            }
        }

    }
    
}
