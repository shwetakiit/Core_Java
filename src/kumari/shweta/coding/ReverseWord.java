package kumari.shweta.coding;

import java.util.Arrays;
import java.util.stream.Collectors;
import java.util.stream.IntStream;

public class ReverseWord {

    //Without using any in build function

    public static void reverseWord(String str) {
        int endIndex = -1;
        String result = "";
        String word = "";
        for (int i = 0; i < str.length(); i++) {
            if (str.charAt(i) != ' ') {
                word = word + str.charAt(i);
            } else {
                for (int j = word.length() - 1; j >= 0; j--) {
                    result = result + word.charAt(j);
                }
                word = "";
                result = result + ' ';
            }
            endIndex = i;
        }
        for (int i = endIndex; i >= 0; i--) {
            if (str.charAt(i) != ' ') {
                result = result + str.charAt(i);
            } else {
                break;
            }
        }
        System.out.println(result);
    }

    private static void reverseWord1(String str) {
        System.out.println(str.length());
        String words[] = str.split(" ");
        String result = "";
        for (String word : words) {
            for (int i = word.length() - 1; i >= 0; i--) {
                result = result + word.charAt(i);
            }
            result = result + ' ';
        }
        System.out.println(result.trim());

    }

    private static void rverseUsingStream(String str) {
        Arrays.stream(str.split(" ")).map(word-> IntStream.range(0,str.length()).mapToObj(
                i->word.charAt(word.length()-1-i)
                ).map(String::valueOf).collect(Collectors.joining())
                .Coll


        )

    }

    public static void main(String[] args) {
        String str = "this is my first code";
        reverseWord(str);
        reverseWord1(str);
        rverseUsingStream(str);
    }


}
