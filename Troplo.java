import java.util.*;
public class Troplo {

    static class Edge {
        int src;
        int dest;
        public Edge(int s, int d){
            this.src=s;
            this.dest=d;
        }
    }
    static void craeteGraph(ArrayList<Edge> graph[]){
        for(int i=0; i<graph.length; i++){
            graph[i]=new ArrayList<>();
        }
        graph[0].add(new Edge(0,1));
        graph[0].add(new Edge(0,2));
        graph[1].add(new Edge(1,0));
        graph[1].add(new Edge(1,3));
        graph[2].add(new Edge(2,0));
        graph[2].add(new Edge(2,3));
        graph[3].add(new Edge(3,1));
        graph[3].add(new Edge(3,2));
    }
    public static void topsortcal(ArrayList<Edge> graph[],int indeg[]){
        for(int i=0; i<graph.length;i++){
            int v=i;
           for(int j=0; j<graph[v].size(); j++){
             Edge e= graph[v].get(j);
             indeg[e.dest]++;
           }
        }
    }
    public static void topSort(ArrayList<Edge> graph[]){
        int indeg[]=new int[graph.length];
        topsortcal(graph, indeg);
        Queue<Integer>q=new LinkedList<>();
        for(int i=0; i<indeg.length; i++){
            if(indeg[i]==0){
                q.add(i);
            }
        }
        while(!q.isEmpty()){
            int curr=q.remove();
            System.out.println(curr+" ");
            for(int i=0; i<graph[curr].size(); i++){
                Edge e= graph[curr].get(i);
                indeg[e.dest]--;
                if(indeg[e.dest]==0){
                    q.add(e.dest);
                }
            }
        }
    }

}

