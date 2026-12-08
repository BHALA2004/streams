package streamexercises;

import java.util.LinkedHashMap;
import java.util.Map;
import java.util.stream.Collectors;

public class FindFirstNonRepeatedInString {
    public static void main(String[] args) {

        String input = "hello";

        Map<Character, Long> collect = input
                                       .chars()
                                       .mapToObj(c -> (char) c)
                                       .collect(Collectors.groupingBy(c -> c, LinkedHashMap::new, Collectors.counting()));

        Character c1 = collect.entrySet()
                .stream()
                .filter(characterLongEntry -> characterLongEntry.getValue() == 1)
                .map(characterLongEntry -> characterLongEntry.getKey())
                .findFirst()
                .get();

        System.out.println(c1);


    }
}
