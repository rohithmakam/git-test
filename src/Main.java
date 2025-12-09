import java.util.ArrayList;
import java.util.List;
import java.util.function.BinaryOperator;
import java.util.function.UnaryOperator;

public class Main {
    public static void main(String[] args) {
        List<String> list = new ArrayList<>();
        list.add("Rohith");
        list.add("Varun");
        list.add("mahesh");
        list.add("krishna");




        list.forEach(System.out::println);


//        BinaryOperator<Integer> addition = new BinaryOperator<Integer>() {
//            @Override
//            public Integer apply(Integer integer, Integer integer2) {
//                return integer + integer2;
//            }
//        };

        BinaryOperator<Integer> addition = (Integer::sum);
        System.out.println(addition.apply(2));


    }
}
