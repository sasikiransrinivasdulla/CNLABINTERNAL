import java.util.*;
class Checksum {
  static int checksum(int a[], int n) {
    int sum = 0;
    for(int i=0;i<n;i++) sum += a[i];
    while(sum > 255)  // carry wrap
      sum = (sum & 255) + (sum >> 8);
    return (~sum) & 255;
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter number of data bytes: ");
    int n = sc.nextInt();
    int data[] = new int[n];
    System.out.println("Enter data bytes (0-255):");
    for(int i=0;i<n;i++) data[i]=sc.nextInt();

    int chksum = checksum(data, n);
    System.out.println("Checksum generated: " + chksum);

    System.out.print("Enter received data (including checksum): ");
    int m = sc.nextInt();
    int recv[] = new int[m];
    for(int i=0;i<m;i++) recv[i]=sc.nextInt();
    int recvSum = checksum(recv, m);

    if(recvSum == 0)
      System.out.println("✅ No Error detected!");
    else
      System.out.println("❌ Error detected in data!");
  }
}