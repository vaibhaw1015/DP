import java.util.*;
public class minimumCit {
    static class Edge implements Comparable<Edge>{
        int dest;
        int cost;
        public Edge(int d,int c){
            this.dest=d;
            this.cost=c;
        }
        @Override
        public int compareTo(Edge e2){
            return this.cost - e2.cost;
        }
    }
    public static int minCost(int cites[][]){
        PriorityQueue<Edge> pq= new PriorityQueue<>();
        boolean vis[]=new boolean[cites.length];
        pq.add(new Edge(0,0));
        int finalCost=0;
while(!pq.isEmpty()){
    Edge curr=pq.remove();
    if(!vis[curr.dest]){
        vis[curr.dest]=true;
        finalCost+=curr.cost;
        for(int i=0; i< cites[curr.dest].length; i++){
            if(cites[curr.dest][i]!=0 && !vis[i]){
                pq.add(new Edge(i,cites[curr.dest][i]));
            }

        }
    }
}

        return finalCost;


    }
    public static void main(String args[]){
        int cites[][]={{0,10,15,30},
                        {10,0,0,40},
                        {15,0,0,50},
                        {30,40,50,0}};
        System.out.println("Minimum cost to connect all cities: "+minCost(cites));            
    }
    
}
