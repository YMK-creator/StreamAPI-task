import java.util.List;
import java.util.Map;
import java.util.stream.Collectors;

public class MostPopular {
    public static void showMostPopularProduct(List<Order> orders) {
        orders.stream()
                .filter(order -> order.getStatus().equals(OrderStatus.DELIVERED))
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        OrderItem::getProductName, Collectors.summingInt(OrderItem::getQuantity)
                        )
                )
                .entrySet()
                .stream()
                .max(Map.Entry.comparingByValue())
                .map(Map.Entry::getKey)
                .ifPresent(System.out::println);

    }
}
