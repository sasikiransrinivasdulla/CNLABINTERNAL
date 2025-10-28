import java.util.*;
class Dijk {
  public static void main(String[] a) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter vertices: ");
    int n = sc.nextInt();
    int g[][] = new int[n][n];
    System.out.println("Enter cost matrix (0 for no edge):");
    for(int i=0;i<n;i++)
      for(int j=0;j<n;j++)
        g[i][j] = sc.nextInt();
    System.out.print("Enter source vertex: ");
    int s = sc.nextInt();

    int d[] = new int[n], vis[] = new int[n];
    Arrays.fill(d, 9999);
    d[s] = 0;

    for(int i=0;i<n-1;i++){
      int u=-1,min=9999;
      for(int j=0;j<n;j++)
        if(vis[j]==0 && d[j]<min){ min=d[j]; u=j; }
      vis[u]=1;
      for(int v=0;v<n;v++)
        if(g[u][v]!=0 && vis[v]==0 && d[u]+g[u][v]<d[v])
          d[v]=d[u]+g[u][v];
    }

    System.out.println("\nShortest distances:");
    for(int i=0;i<n;i++)
      System.out.println(s+" -> "+i+" = "+d[i]);
  }
}