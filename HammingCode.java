import java.util.*;
class HammingCode {
  public static void main(String[] args) {
    Scanner sc = new Scanner(System.in);
    System.out.print("Enter data bits: ");
    String data = sc.next();

    int r = 0;
    while (Math.pow(2, r) < data.length() + r + 1) r++;
    char[] code = new char[data.length() + r + 1];

    // Insert parity placeholders
    for (int i = 1, j = 0; i < code.length; i++) {
      if ((i & (i - 1)) == 0) code[i] = 'P';
      else code[i] = data.charAt(j++);
    }

    // Calculate parity bits
    for (int i = 1; i < code.length; i *= 2) {
      int x = 0;
      for (int j = i; j < code.length; j += 2 * i)
        for (int k = j; k < j + i && k < code.length; k++)
          if (code[k] == '1') x ^= 1;
      code[i] = (char)(x + '0');
    }

    System.out.print("Generated Hamming Code: ");
    for (int i = code.length - 1; i > 0; i--) System.out.print(code[i]);
  }
}