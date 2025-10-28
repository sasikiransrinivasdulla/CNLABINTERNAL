import java.util.*;
class SelectiveRepeat {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter total frames: ");
    int n = sc.nextInt();
    System.out.print("Enter window size: ");
    int w = sc.nextInt();

    boolean ack[] = new boolean[n];
    int sent = 0;
    while(sent < n) {
      for(int i=sent; i<Math.min(sent+w, n); i++) {
        if(!ack[i]) System.out.println("Frame "+i+" sent");
      }

      System.out.print("Enter ACK frame number (-1 if lost): ");
      int r = sc.nextInt();
      if(r >= 0 && r < n) {
        ack[r] = true;
        System.out.println("ACK received for "+r);
      } else {
        System.out.println("ACK lost! Resending...");
      }

      while(sent < n && ack[sent]) sent++;
    }
    System.out.println("\n✅ All frames transmitted successfully!");
  }
}