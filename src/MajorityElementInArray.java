import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class MajorityElementInArray {
    public static void main(String[] args) {

        int[][] arr = {{1, 2, 1}, {1, 1, 3, 4}};

        long total = Arrays.stream(arr)
                .flatMapToInt(Arrays::stream)
                .count();

        Optional<Integer> result = Arrays.stream(arr)
                .flatMapToInt(Arrays::stream)
                .boxed()
                .collect(Collectors.groupingBy(x -> x, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > total / 2)   // ✅ condition added
                .map(Map.Entry::getKey)
                .findFirst();

        System.out.println(result.isPresent()
                ? "Majority Element: " + result.get()
                : "No Majority Element");
    }
}

