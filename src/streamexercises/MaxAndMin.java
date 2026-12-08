package streamexercises;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;
import java.util.stream.Collectors;

public class MaxAndMin {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 45, 23, 67, 12, 89, 34, 5, 89);

        Optional<Integer> value = numbers.stream()
                .min(Comparator.comparingInt(Integer::intValue));

        Optional<Integer> value1 = numbers.stream()
                        .max(Comparator.comparing(Integer::intValue));

        Optional<Integer> collect = numbers.stream().collect(Collectors.maxBy(Integer::compareTo));
        Optional<Integer> collect1 = numbers.stream().collect(Collectors.minBy(Integer::compareTo));


        System.out.println(value.get());
        System.out.println(value1.get());
        System.out.println(collect.get());
        System.out.println(collect1.get());



    }
}
