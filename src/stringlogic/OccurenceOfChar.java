package stringlogic;

import java.util.Map;
import java.util.function.Function;
import java.util.stream.Collectors;

public class OccurenceOfChar {
    public static void main(String[] args) {
    String str = "Mahesh Rangrao Ghatage";
    str.chars().mapToObj(c->(char)c)
            .collect(Collectors.groupingBy(
                    Function.identity(),
                    Collectors.counting()
            )).forEach((k,v)-> System.out.println(k+" : "+v));

    }
}
