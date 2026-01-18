import java.util.List;
import java.util.stream.Collectors;

public class MoreThanFive {
    public static void showMoreThanFive(List<Order> orders) {
        orders.stream()
                .collect(Collectors.groupingBy(Order::getCustomer, Collectors.counting()))
                .entrySet()
                .stream()
                .filter(e -> e.getValue() > 5)
                .forEach(e -> System.out.println(e.getKey()));
    }
}
