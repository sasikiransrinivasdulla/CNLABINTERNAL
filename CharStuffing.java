import java.util.*;
class CharStuffing {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter data: ");
    String data = sc.nextLine();

    // Replace FLAG and ESC characters with ESC sequence
    data = data.replace("ESC", "ESC ESC").replace("FLAG", "ESC FLAG");

    System.out.println("After Character Stuffing: FLAG " + data + " FLAG");
  }
}