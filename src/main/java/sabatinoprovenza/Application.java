package sabatinoprovenza;

import sabatinoprovenza.entities.Customer;
import sabatinoprovenza.entities.Order;
import sabatinoprovenza.entities.Product;

import java.time.LocalDate;
import java.util.*;
import java.util.stream.Collectors;

public class Application {

    public static void main(String[] args) {
        Customer customer1 = new Customer(213213265, "Mario Rossi", 1);
        Customer customer2 = new Customer(313213265, "Luigi Bianchi", 1);
        Customer customer3 = new Customer(413213265, "Matteo Blu", 2);
        Customer customer4 = new Customer(513213265, "Marco Verdi", 1);


        List<Product> products1 = new ArrayList<>();
        List<Product> products2 = new ArrayList<>();
        List<Product> products3 = new ArrayList<>();
        List<Product> products4 = new ArrayList<>();


        Product product1 = new Product(1111111, "Laptop", "Tech", 800);
        Product product2 = new Product(2222222, "Duck", "Baby", 15);
        Product product3 = new Product(3333333, "Gun", "Boys", 999);
        Product product4 = new Product(4444444, "Peluche", "Baby", 20);
        Product product5 = new Product(5555555, "Libro", "Books", 120);

        //LISTA PRODOTTI
        List<Product> products = new ArrayList<>();
        products.add(product1);
        products.add(product2);
        products.add(product3);
        products.add(product4);
        products.add(product5);

        Order order1 = new Order(9999999, "Delivered", LocalDate.now().minusDays(3), LocalDate.now(), products1, customer1);
        Order order2 = new Order(8888888, "Delivered", LocalDate.now().minusDays(10), LocalDate.now(), products2, customer2);
        Order order3 = new Order(7777777, "Delivered", LocalDate.now().minusDays(20), LocalDate.now(), products3, customer3);
        Order order4 = new Order(6666666, "Delivered", LocalDate.now().minusDays(25), LocalDate.now(), products4, customer4);


        //LISTA ORDINI
        List<Order> orders = new ArrayList<>();
        orders.add(order1);
        orders.add(order2);
        orders.add(order3);
        orders.add(order4);


        //AGGIUNTA PRODOTTI AGLI ORDINI
        order1.addProduct(product1);
        order2.addProduct(product2);
        order3.addProduct(product3);
        order4.addProduct(product4);


        //ES1
        Map<Customer, List<Order>> ordersByCustomer = orders.stream().collect(Collectors.groupingBy(order -> order.getCustomer()));
        ordersByCustomer.forEach((customer, customerOrders) -> {
            System.out.println("ESERCIZIO 1: " + customer.getName() + " --- " + customerOrders);
        });

        // ES2
        Map<Customer, Double> totalByCustomer =
                orders.stream()
                        .collect(Collectors.groupingBy(
                                (o -> o.getCustomer()),
                                Collectors.summingDouble(order ->
                                        order.getProducts()
                                                .stream()
                                                .mapToDouble((p -> p.getPrice()))
                                                .sum()
                                )
                        ));

        totalByCustomer.forEach((customer, total) ->
                System.out.println("ESERCIZIO 2: " + customer.getName() + " ha speso: " + total + "€")
        );

        //ES3
        List<Product> top2MostExpensive =
                products.stream()
                        .sorted(Comparator.comparingDouble(Product::getPrice).reversed())
                        .limit(2)
                        .toList();

        top2MostExpensive.forEach(p ->
                System.out.println("ESERCIZIO 3 " + p.getName() + " - " + p.getPrice() + "€")
        );

        //ES4
        OptionalDouble averageImports =
                orders.stream()

                        .mapToDouble(order -> {

                            double total = 0;

                            for (Product product : order.getProducts()) {
                                total += product.getPrice();
                            }

                            return total;
                        })
                        .average();
        if (averageImports.isPresent())
            System.out.println("ESERCIZIO 4: Media importi degli ordini: " + averageImports.getAsDouble() + "€");


        //ES5
        Map<String, Double> priceSumForCategory = products.stream().collect(Collectors.groupingBy(Product -> Product.getCategory(), Collectors.summingDouble(Product -> Product.getPrice())));

        priceSumForCategory.forEach((catecory, total) -> System.out.println("ESERCIZIO 5: " + catecory + "---" + total + "€"));
    }
}
