import java.util.*;
class BitStuffing {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter bit stream: ");
    String input = sc.next();

    String result = "";
    int count = 0;
    for (char bit : input.toCharArray()) {
      result += bit;
      if (bit == '1') count++; else count = 0;
      if (count == 5) {
        result += '0';  // Stuff a 0 after five 1’s
        count = 0;
      }
    }
    System.out.println("After Bit Stuffing: " + result);
  }
}