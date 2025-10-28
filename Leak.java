import java.util.*;
class Leak {
  public static void main(String[] a) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter bucket size: ");
    int b = sc.nextInt();
    System.out.print("Enter output rate: ");
    int out = sc.nextInt();
    System.out.print("Enter number of packets: ");
    int n = sc.nextInt();
    int pkt[] = new int[n];
    System.out.println("Enter packet sizes:");
    for(int i=0;i<n;i++) pkt[i]=sc.nextInt();
    int rem=0;
    for(int i=0;i<n;i++){
      System.out.println("\nPacket "+(i+1)+" size "+pkt[i]);
      if(pkt[i]+rem > b)
        System.out.println("Bucket overflow! Packet dropped");
      else{
        rem += pkt[i];
        System.out.println("Bytes in bucket: "+rem);
      }
      rem = Math.max(0, rem - out);
      System.out.println("After leakage: "+rem+" bytes left");
    }
  }
}