import java.util.List;

public class UniqueCities {
    public static void showAllCities(List<Order> orders) {
        orders.stream()
                .map(Order::getCustomer)
                .map(Customer::getCity)
                .distinct()
                .forEach(System.out::println);
    }
}
