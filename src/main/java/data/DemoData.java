package data;

import model.Order;
import model.Restaurant;
import org.springframework.stereotype.Component;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.stream.Collectors;

/**
 * In-memory podaci za demonstraciju aplikacije
 * Sadrži demo restorane i narudžbe
 */
@Component
public class DemoData {

    private static List<Restaurant> restaurants = new ArrayList<>();
    private static List<Order> orders = new ArrayList<>();
    private static Long restaurantIdCounter = 1L;
    private static Long orderIdCounter = 1L;

    static {
        initializeRestaurants();
        initializeOrders();
    }

    private static void initializeRestaurants() {
        restaurants.add(new Restaurant(
                restaurantIdCounter++,
                "Pizza Napoli",
                "Italijanska",
                4.5,
                Arrays.asList("Glovo", "Korpa"),
                "Zmaja od Bosne 12, Sarajevo",
                true
        ));

        restaurants.add(new Restaurant(
                restaurantIdCounter++,
                "Burger House",
                "Fast Food",
                4.2,
                Arrays.asList("Glovo"),
                "Ferhadija 25, Sarajevo",
                true
        ));

        restaurants.add(new Restaurant(
                restaurantIdCounter++,
                "Sushi Master",
                "Japanska",
                4.8,
                Arrays.asList("Korpa", "Glovo"),
                "Titova 8, Sarajevo",
                true
        ));

        restaurants.add(new Restaurant(
                restaurantIdCounter++,
                "Ćevabdžinica Željo",
                "Bosanska",
                4.7,
                Arrays.asList("Glovo", "Korpa"),
                "Kundurdžiluk 19, Sarajevo",
                true
        ));

        restaurants.add(new Restaurant(
                restaurantIdCounter++,
                "Wok Express",
                "Kineska",
                4.3,
                Arrays.asList("Glovo"),
                "Džemala Bijedića 185, Sarajevo",
                true
        ));
    }

    private static void initializeOrders() {
        orders.add(new Order(
                orderIdCounter++,
                "Amir Hodžić",
                1L,
                "Pizza Napoli",
                "Pizza Margherita, Coca Cola",
                "Grbavička 15, Sarajevo",
                "DELIVERED",
                "Glovo",
                18.50
        ));

        orders.add(new Order(
                orderIdCounter++,
                "Selma Begić",
                3L,
                "Sushi Master",
                "California Roll, Miso Soup",
                "Alipašina 41, Sarajevo",
                "CONFIRMED",
                "Korpa",
                32.00
        ));

        orders.add(new Order(
                orderIdCounter++,
                "Edin Softić",
                4L,
                "Ćevabdžinica Željo",
                "10 ćevapa, somun, kajmak",
                "Trg Heroja 7, Sarajevo",
                "PENDING",
                "Glovo",
                12.00
        ));
    }

    // Metode za Restaurant
    public List<Restaurant> getAllRestaurants() {
        return new ArrayList<>(restaurants);
    }

    public Restaurant getRestaurantById(Long id) {
        return restaurants.stream()
                .filter(r -> r.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void addRestaurant(Restaurant restaurant) {
        restaurant.setId(restaurantIdCounter++);
        restaurants.add(restaurant);
    }

    // Metode za Order
    public List<Order> getAllOrders() {
        return new ArrayList<>(orders);
    }

    public Order getOrderById(Long id) {
        return orders.stream()
                .filter(o -> o.getId().equals(id))
                .findFirst()
                .orElse(null);
    }

    public void addOrder(Order order) {
        order.setId(orderIdCounter++);
        orders.add(order);
    }

    public List<Order> getOrdersByRestaurantId(Long restaurantId) {
        return orders.stream()
                .filter(o -> o.getRestaurantId().equals(restaurantId))
                .collect(Collectors.toList());
    }

    public void updateOrderStatus(Long orderId, String newStatus) {
        Order order = getOrderById(orderId);
        if (order != null) {
            order.setStatus(newStatus);
        }
    }
}
