public class Unionfind {
    static int n =7;
    static int pair[]=new int[n];
     static int rank[]=new int[n];
     public static void init(){
        for(int i=0; i<n; i++){
          pair[i]=i;

        }
     }
     public static int find(int x){
        if(x==pair[x]){
            return x;
        }
        return find(pair[x]);
     }
     public static void union(int a,int b){
        int pairA=find(a);
        int pairB=find(b);
        if(rank[pairA]==rank[pairB]){
            pair[pairB]=pairA;
            rank[pairA]++;   
        } else if(rank[pairA]<rank[pairB]){
            pair[pairA]=pairB;
        } else{
            pair[pairB]=pairA;
        }
     }
     public static void main(String[] args) {
        init();
        union(0, 1);
        union(2, 3);
        union(4, 5);
        union(5, 6);
        union(3, 4);
        union(1, 4);
        for(int i=0; i<n; i++){
            System.out.println(i+" "+find(i));
        }
     }



    
}
