package functionalprogramming;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.List;
import java.util.function.Function;
import java.util.stream.Collectors;

public class FunctionalProgramming {

    public static void main(String[] args) {

        List<Integer> numbers = List.of(1, 2, 3, 4, 5);
        List<Integer> evenNumbers = new ArrayList<>();

//        //imperative
//        for (Integer number : numbers) {
//            if (number % 2 == 0) {
//                evenNumbers.add(number);
//            }
//        }
//        System.out.println(evenNumbers);

//        //declarative
//        numbers.stream().filter(n -> n % 2 == 0).forEach(System.out::println);


//        var result = numbers.stream()
//                .filter(n -> n % 2 == 1)
//                .map(n -> n * 2)
//                .distinct()
//                .sorted(Comparator.reverseOrder())
//                .collect(Collectors.toList());


//        var result = numbers.stream().filter(n -> n % 2 == 0).reduce(0, (a, b) -> a + b);
//
        List<String> words = List.of("a", "a", "b", "c");
//
//        words.stream().map(String::length).forEach(System.out::println);
//
//        Map<String, Long> collect = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
//
//        System.out.println(collect);


        var collect = words.stream().collect(Collectors.groupingBy(Function.identity(), Collectors.counting()));
        System.out.println(collect);

        List<Integer> integers = List.of(1, 2, 3, 4, 5);

        //single thread - main thread - sequentially
        integers.stream().forEach(n -> System.out.println(Thread.currentThread().getName() + ":" + n));
        integers.parallelStream().forEach(n -> System.out.println(Thread.currentThread().getName() + ":" + n)); // overhead -100element


        //ForkJoinPoll - 4core - 4thread - 1main, worker1, worker2...

    }

}

class Account {

    private BigDecimal balance;

    void addBalance(BigDecimal amount) {
        this.balance = balance.add(amount);
    }

    BigDecimal getBalance() {
        return balance;
    }


}
