package Week08Theory;

import java.util.Arrays;

public class Example01 {
    static void main() {
        String pattern="AAAABBAAACTHA";
        int numbers[]=new int[100];
        for (int i=0;i<pattern.length();i++){
            if (pattern.charAt(i)=='A'){
                numbers[0]++;
            }
            if (pattern.charAt(i)=='B'){
                numbers[1]++;
            }


        }
        System.out.println(Arrays.toString(numbers));

    }
}
