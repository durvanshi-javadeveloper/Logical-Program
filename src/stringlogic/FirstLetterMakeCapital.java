package stringlogic;

import java.util.Arrays;
import java.util.stream.Collectors;

public class FirstLetterMakeCapital {
    public static void main(String[] args) {
        String str = "mahesh rangrao ghatage";
        String result = Arrays.stream(str.split(" "))
                .map(word -> word.substring(0, 1).toUpperCase() + word.substring(1))
                .collect(Collectors.joining("#"));
        System.out.println(result);

    }
}
