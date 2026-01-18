import java.util.List;

public class AverageCheck {
    public static void showAverageCheck(List<Order> orders) {
        orders.stream()
                .filter(order -> order.getStatus() == OrderStatus.DELIVERED)
                .mapToDouble(order ->
                        order.getItems().stream()
                                .mapToDouble(item -> item.getPrice() * item.getQuantity())
                                .sum()
                )
                .average()
                .ifPresent(System.out::println);
    }
}
