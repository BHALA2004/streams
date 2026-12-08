package streamexercises;

import java.util.Arrays;
import java.util.Comparator;
import java.util.List;
import java.util.Optional;

public class FIndSecondHighest {
    public static void main(String[] args) {

        List<Integer> numbers = Arrays.asList(10, 45, 23, 67, 12, 89, 34, 5, 89, 67);

        Optional<Integer> first = numbers.stream()
                .distinct()
                .sorted()
                .skip(1)
                .findFirst();

        Comparator<Integer> comparator = Comparator.reverseOrder();

        Optional<Integer> second = numbers.stream()
                .distinct()
                .sorted(comparator)
                .skip(1)
                .findFirst();

        System.out.println(first.get());
        System.out.println(second.get());

    }
}
