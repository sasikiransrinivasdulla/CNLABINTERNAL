import java.util.*;
class CRC {
  static String divide(String data, String gen) {
    char[] a = data.toCharArray();
    char[] b = gen.toCharArray();
    int gl = b.length;

    for (int i = 0; i <= a.length - gl; i++)
      if (a[i] == '1')
        for (int j = 0; j < gl; j++)
          a[i + j] = (a[i + j] == b[j]) ? '0' : '1';
    return new String(a);
  }

  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter data bits: ");
    String data = sc.next();

    String[] gen = {
      "1100000001111",      // CRC-12
      "11000000000000101",  // CRC-16
      "10001000000100001"   // CRC-CCITT
    };
    String[] name = {"CRC-12", "CRC-16", "CRC-CCITT"};

    for (int i = 0; i < 3; i++) {
      String temp = data + "0".repeat(gen[i].length() - 1);
      String rem = divide(temp, gen[i]);
      System.out.println(name[i] + " Remainder: " + 
          rem.substring(rem.length() - gen[i].length() + 1));
    }
  }
}