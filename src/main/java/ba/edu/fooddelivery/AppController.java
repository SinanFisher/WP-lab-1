package ba.edu.fooddelivery;

import data.DemoData;
import model.Order;
import model.Restaurant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestParam;

import java.util.List;

/**
 * Glavni kontroler aplikacije
 * Sadrži sve rute za prikaz restorana, narudžbi i akcija
 */
@Controller
public class AppController {

    @Autowired
    private DemoData demoData;

    /**
     * Početna stranica - preusmjerava na listu restorana
     */
    @GetMapping("/")
    public String home() {
        return "redirect:/restaurants";
    }

    /**
     * GET ruta 1: Lista svih restorana (Model A)
     * Prikazuje sve dostupne restorane sa platformama za dostavu
     */
    @GetMapping("/restaurants")
    public String listRestaurants(Model model) {
        List<Restaurant> restaurants = demoData.getAllRestaurants();
        model.addAttribute("restaurants", restaurants);
        model.addAttribute("pageTitle", "Dostupni Restorani");
        return "list-restaurants";
    }

    /**
     * GET ruta 2: Lista svih narudžbi (Model B)
     * Prikazuje sve narudžbe sa statusom i detaljima
     */
    @GetMapping("/orders")
    public String listOrders(Model model) {
        List<Order> orders = demoData.getAllOrders();
        model.addAttribute("orders", orders);
        model.addAttribute("pageTitle", "Sve Narudžbe");
        return "list-orders";
    }

    /**
     * GET ruta 3: Stranica za kreiranje nove narudžbe (akcija)
     * Omogućava korisniku da naruči hranu iz odabranog restorana
     */
    @GetMapping("/orders/place/{restaurantId}")
    public String placeOrderForm(@PathVariable Long restaurantId, Model model) {
        Restaurant restaurant = demoData.getRestaurantById(restaurantId);

        if (restaurant == null) {
            return "redirect:/restaurants";
        }

        model.addAttribute("restaurant", restaurant);
        model.addAttribute("pageTitle", "Naruči iz: " + restaurant.getName());
        return "place-order";
    }

    /**
     * POST akcija: Potvrda narudžbe
     * Kreira novu narudžbu i dodaje je u listu
     */
    @PostMapping("/orders/confirm")
    public String confirmOrder(
            @RequestParam String customerName,
            @RequestParam Long restaurantId,
            @RequestParam String items,
            @RequestParam String deliveryAddress,
            @RequestParam String deliveryPlatform,
            @RequestParam double totalPrice,
            Model model) {

        Restaurant restaurant = demoData.getRestaurantById(restaurantId);

        if (restaurant == null) {
            return "redirect:/restaurants";
        }

        Order newOrder = new Order();
        newOrder.setCustomerName(customerName);
        newOrder.setRestaurantId(restaurantId);
        newOrder.setRestaurantName(restaurant.getName());
        newOrder.setItems(items);
        newOrder.setDeliveryAddress(deliveryAddress);
        newOrder.setDeliveryPlatform(deliveryPlatform);
        newOrder.setTotalPrice(totalPrice);
        newOrder.setStatus("PENDING");

        demoData.addOrder(newOrder);

        model.addAttribute("order", newOrder);
        model.addAttribute("message", "Vaša narudžba je uspješno kreirana!");

        return "order-success";
    }

    /**
     * Dodatna GET ruta: Prikaz narudžbi za specifičan restoran
     * Pokazuje relaciju 1:N između Restaurant i Order
     */
    @GetMapping("/restaurants/{id}/orders")
    public String restaurantOrders(@PathVariable Long id, Model model) {
        Restaurant restaurant = demoData.getRestaurantById(id);

        if (restaurant == null) {
            return "redirect:/restaurants";
        }

        List<Order> restaurantOrders = demoData.getOrdersByRestaurantId(id);

        model.addAttribute("restaurant", restaurant);
        model.addAttribute("orders", restaurantOrders);
        model.addAttribute("pageTitle", "Narudžbe iz: " + restaurant.getName());

        return "restaurant-orders";
    }
}
