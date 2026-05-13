import java.util.Arrays;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class FindMajorityelementInArray {

    public static void main(String[] args) {
        int arr[] = {1, 2, 1, 3, 1, 5, 1, 6, 1};
        long total = Arrays.stream(arr).count();

        Optional<Integer> result = Arrays.stream(arr).boxed()
                .collect(Collectors.groupingBy(e -> e, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > total / 2)
                .map(Map.Entry::getKey)
                .findFirst();

        System.out.println("Mejority Element is " + result.get());
    }
}
