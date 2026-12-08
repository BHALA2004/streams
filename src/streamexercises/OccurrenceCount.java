package streamexercises;

import java.util.Map;
import java.util.stream.Collectors;

public class OccurrenceCount {
    public static void main(String[] args) {
        String input = "programming";

        Map<Character, Long> collect = input.chars()
                                            .mapToObj(c -> (char) c)
                                            .collect(Collectors.groupingBy(c -> c, Collectors.counting()));

        System.out.println(collect);
    }
}
