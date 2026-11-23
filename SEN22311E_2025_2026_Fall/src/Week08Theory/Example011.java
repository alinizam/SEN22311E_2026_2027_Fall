package Week08Theory;

import java.util.Arrays;

public class Example011 {
    static void main() {
        String pattern="AAAABBAAACTHA";
        int numbers[]=new int[100];
        for (int i=0;i<pattern.length();i++){
            System.out.println((int)(pattern.charAt(i)));
            numbers[pattern.charAt(i)-'A']++;
        }
        System.out.println(Arrays.toString(numbers));

    }
}
