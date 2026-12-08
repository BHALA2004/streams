package streamexercises;

import java.util.*;
import java.util.stream.Collectors;

public class DuplicateElement {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(
                10, 20, 30, 40, 20, 50, 10, 60, 30, 70
        );

        Map<Integer, List<Integer>> collect1 = numbers.stream()
                .collect(Collectors.groupingBy(Integer::intValue));

        Map<Integer, Long> collect = numbers.stream()
                .collect(Collectors.groupingBy(Integer::intValue, Collectors.counting()));

        Map<Integer, Set<Integer>> collect2 = numbers.stream()
                .collect(Collectors.groupingBy(Integer::intValue, Collectors.toSet()));



        System.out.println(collect);
        System.out.println(collect1);
        System.out.println(collect2);


    }
}
