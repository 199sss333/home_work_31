package kg.attractor.java.homework.domain;

import java.util.*;
import java.util.stream.Collectors;

import kg.attractor.java.homework.util.NotImplementedException;

public class Order {
    // Этот блок кода менять нельзя! НАЧАЛО!
    private final Customer customer;
    private final List<Item> items;
    private final boolean homeDelivery;
    private transient double total = 0.0d;

    public Order(Customer customer, List<Item> orderedItems, boolean homeDelivery) {
        this.customer = customer;
        this.items = List.copyOf(orderedItems);
        this.homeDelivery = homeDelivery;
    }

    @Override
    public boolean equals(Object o) {
        if (this == o) return true;
        if (o == null || getClass() != o.getClass()) return false;
        Order order = (Order) o;
        return homeDelivery == order.homeDelivery &&
                Objects.equals(customer, order.customer);
    }

    @Override
    public int hashCode() {
        return Objects.hash(customer, homeDelivery);
    }

    public List<Item> getItems() {
        return items;
    }

    public boolean isHomeDelivery() {
        return homeDelivery;
    }

    public Customer getCustomer() {
        return customer;
    }

    public double getTotal() {
        return total;
    }
    // Этот блок кода менять нельзя! КОНЕЦ!

    //----------------------------------------------------------------------
    //------   Реализация ваших методов должна быть ниже этой линии   ------
    //----------------------------------------------------------------------

    public void calculateTotal() {
        this.total = this.items.stream()
                .mapToDouble(Item::getPrice)
                .sum();
    }

    public static void printOrders(List<Order> orders) {
        orders.stream()
                .forEach(System.out::println);
    }

    public static List<Order> getTopInByTotal(List<Order> orders, int n) {
        return orders.stream()
                .sorted(Comparator.comparing(Order::getTotal).reversed())
                .limit(n)
                .collect(Collectors.toList());
    }

    public static List<Order> getMinInByTotal(List<Order> orders ,int n) {
        return orders.stream()
                .sorted(Comparator.comparing(Order::getTotal))
                .limit(n)
                .collect(Collectors.toList());
    }

    public static List<Order> deliveryHouse(List<Order> orders) {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .collect(Collectors.toList());
    }

    public static Optional<Order> getLeastProfitableHomeDelivery(List<Order> orders) {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .min(Comparator.comparing(Order::getTotal));
    }



    public static Optional<Order> maxProfitHomeDelivery(List<Order> orders) {
        return orders.stream()
                .filter(Order::isHomeDelivery)
                .max(Comparator.comparing(Order::getTotal));
    }

    public static List<Order> filterByTotalRange(List<Order> orders,double minTotal,double maxTotal){
        return orders.stream()
                .filter(order -> order.getTotal() > minTotal && order.getTotal() < maxTotal)
                .collect(Collectors.toList());
    }

    public static double calculateAllOrdersTotal(List<Order> orders){
        return orders.stream().mapToDouble(Order::getTotal)
                .sum();
    }

    public static Set<String> getUniqueEmails(List<Order> orders){
        return orders.stream()
                .map(order -> order.getCustomer().getEmail())
                .collect(Collectors.toCollection(TreeSet::new));
    }
}
