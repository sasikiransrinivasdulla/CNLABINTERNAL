import java.util.*;
class DVR {
  public static void main(String[] a) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter number of nodes: ");
    int n = sc.nextInt();
    int g[][] = new int[n][n], d[][] = new int[n][n];
    System.out.println("Enter cost matrix (999 for no link):");
    for(int i=0;i<n;i++)
      for(int j=0;j<n;j++)
        g[i][j] = sc.nextInt();

    // initial distance setup
    for(int i=0;i<n;i++)
      for(int j=0;j<n;j++)
        d[i][j] = g[i][j];

    // distance vector update
    for(int k=0;k<n;k++)
      for(int i=0;i<n;i++)
        for(int j=0;j<n;j++)
          if(d[i][j] > d[i][k] + d[k][j])
            d[i][j] = d[i][k] + d[k][j];

    System.out.println("\nRouting tables:");
    for(int i=0;i<n;i++){
      System.out.println("Node "+i+":");
      for(int j=0;j<n;j++)
        System.out.println("To "+j+" cost = "+d[i][j]);
      System.out.println();
    }
  }
}
