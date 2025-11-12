package ba.edu.fooddelivery;

import model.MenuItem;
import model.Restaurant;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;
import repository.MenuItemRepository;
import repository.RestaurantRepository;

import java.util.List;
import java.util.Optional;

@Controller
@RequestMapping("/menuitems")
public class MenuItemController {

    @Autowired
    private MenuItemRepository menuItemRepository;

    @Autowired
    private RestaurantRepository restaurantRepository;

    @GetMapping
    public String list(Model model, @RequestParam(required = false) Long restaurantId) {
        List<MenuItem> items = (restaurantId != null)
                ? menuItemRepository.findByRestaurantId(restaurantId)
                : menuItemRepository.findAll();
        model.addAttribute("menuItems", items);
        model.addAttribute("restaurants", restaurantRepository.findAll());
        return "list-menuitems";
    }

    @GetMapping("/new")
    public String newForm(Model model) {
        model.addAttribute("menuItem", new MenuItem());
        model.addAttribute("restaurants", restaurantRepository.findAll());
        return "new-menuitem";
    }

    @PostMapping("/save")
    public String save(@ModelAttribute MenuItem menuItem, @RequestParam Long restaurantId) {
        restaurantRepository.findById(restaurantId).ifPresent(menuItem::setRestaurant);
        menuItemRepository.save(menuItem);
        return "redirect:/menuitems";
    }

    @GetMapping("/edit/{id}")
    public String edit(@PathVariable Long id, Model model) {
        MenuItem item = menuItemRepository.findById(id).orElseThrow();
        model.addAttribute("menuItem", item);
        model.addAttribute("restaurants", restaurantRepository.findAll());
        return "edit-menuitem";
    }

    @PostMapping("/update")
    public String update(@ModelAttribute MenuItem menuItem, @RequestParam Long restaurantId) {
        restaurantRepository.findById(restaurantId).ifPresent(menuItem::setRestaurant);
        menuItemRepository.save(menuItem);
        return "redirect:/menuitems";
    }
}
