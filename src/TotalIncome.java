import java.util.List;

public class TotalIncome {
    public static void showPrice(List<Order> orders) {
        System.out.println(
                orders.stream()
                        .filter(order -> order.getStatus().equals(OrderStatus.DELIVERED))
                        .flatMap(order -> order.getItems().stream())
                        .mapToDouble(item -> item.getPrice() * item.getQuantity())
                        .sum()
        );
    }
}
