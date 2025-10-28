import java.util.*;
class StopWait {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter total number of frames: ");
    int n = sc.nextInt();
    for(int i=0; i<n; i++) {
      System.out.println("\nSending Frame: " + i);
      System.out.print("Frame received correctly? (yes/no): ");
      String resp = sc.next();
      if(resp.equalsIgnoreCase("yes"))
        System.out.println("ACK received for Frame " + i);
      else {
        System.out.println("Frame lost! Resending Frame " + i);
        i--; // resend same frame
      }
    }
    System.out.println("\n✅ All frames transmitted successfully!");
  }
}