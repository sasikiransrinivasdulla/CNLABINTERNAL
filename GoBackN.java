import java.util.*;
class GoBackN {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter total frames: ");
    int n = sc.nextInt();
    System.out.print("Enter window size: ");
    int w = sc.nextInt();

    int sent = 0;
    while(sent < n) {
      int end = Math.min(sent + w, n);
      System.out.println("\nSending frames " + sent + " to " + (end-1));
      for(int i=sent;i<end;i++)
        System.out.println("Frame " + i + " sent");

      System.out.print("Enter last ACK received (-1 for lost): ");
      int ack = sc.nextInt();
      if(ack == -1)
        System.out.println("Timeout! Resending window...");
      else {
        sent = ack + 1;
        System.out.println("ACK received for frame " + ack);
      }
    }
    System.out.println("\n✅ All frames sent successfully!");
  }
}