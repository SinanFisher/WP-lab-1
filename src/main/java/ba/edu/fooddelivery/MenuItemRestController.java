package ba.edu.fooddelivery;

import model.MenuItem;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;
import repository.MenuItemRepository;

import java.util.List;

@RestController
@RequestMapping("/api/menuitems")
public class MenuItemRestController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @GetMapping
    public List<MenuItem> all() {
        return menuItemRepository.findAll();
    }

    @GetMapping("/restaurant/{restaurantId}")
    public List<MenuItem> byRestaurant(@PathVariable Long restaurantId) {
        return menuItemRepository.findByRestaurantId(restaurantId);
    }

    @PostMapping
    public MenuItem create(@RequestBody MenuItem menuItem) {
        return menuItemRepository.save(menuItem);
    }
}
