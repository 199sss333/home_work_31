package kg.attractor.java.homework.domain;

import java.util.Comparator;
import java.util.List;
import java.util.Map;
import java.util.Optional;
import java.util.stream.Collectors;

public class OrdersService {

    public static Map<String, List<Order>> groupOrdersByCustomerName(List<Order> orders){
        return orders.stream()
                .collect(Collectors.groupingBy(order -> order.getCustomer().getFullName()));
    }

    public static Map<String, Double> getTotalSum(List<Order> orders){
        return orders.stream()
                .collect(Collectors.groupingBy(
                        order -> order.getCustomer().getFullName(),
                        Collectors.summingDouble(Order :: getTotal)
                ));
    }

    public static Optional<String> getCustomerNameWithMaxTotal(List<Order> orders) {
        Map<String, Double> totals = getTotalSum(orders);
        return totals.entrySet().stream()
                .max(Comparator.comparing(Map.Entry :: getValue))
                        .map(Map.Entry :: getKey);
}

public static Optional<String> getCustomerNameWithMinTotal(List<Order> orders) {
        Map<String, Double> totals = getTotalSum(orders);
        return totals.entrySet().stream()
                .min(Comparator.comparing(Map.Entry:: getValue))
                .map(Map.Entry :: getKey);
}

public static Map<String, Long> groupsItemsByCount(List<Order> orders){
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item :: getName,Collectors.counting()
                ));
}
public static Map<String, Long> itemsCount(List<Order> orders){
        return orders.stream()
                .flatMap(order -> order.getItems().stream())
                .collect(Collectors.groupingBy(
                        Item :: getName,Collectors.counting()
                ));
}

public static List<String> getEmailAndWhoOrderedItems(List<Order> orders,String itemName){
        return orders.stream()
                .filter(order -> order.getItems().stream()
                        .anyMatch(item -> item.getName().equalsIgnoreCase(itemName)))
                .map(order -> order.getCustomer().getEmail())
                .distinct()
                .collect(Collectors.toList());
}

}
