import java.util.Arrays;
import java.util.Collections;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class Majority {
    public static void main(String[] args) {
        int[][] arr = {{1, 2, 1}, {1, 1, 3, 4}};

        long total = Arrays.stream(arr).flatMapToInt(Arrays::stream).count();
        Optional<Integer> result = Arrays.stream(arr).flatMapToInt(Arrays::stream)
                .boxed()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > total / 2)
                .map(Map.Entry::getKey)
                .findFirst();

        System.out.println(result.get());

    }
}
