package re.b2_ss7.controller;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.ModelAttribute;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import re.b2_ss7.model.Dish;

import java.util.Arrays;
import java.util.List;

/**
 * Phân tích lỗi logic
 * việc lặp lại đoạn code khởi tọa danh sách categories ở cả 3 method vi phạm nguyên tắc DRY
 * Gây ra sự trùng lặp mã nguồn làm khó bảo trì
 * Nếu sau này dự án có lớn thì gây phình to code, làm lu mờ đi logic nghiệp vụ chính
 */

@Controller
@RequestMapping("/merchant/dish")
public class DishController {
    @ModelAttribute("categories")
    public List<String> getCategories() {
        return Arrays.asList("Đồ uống", "Món chính", "Tráng miệng", "Topping");
    }

    // API 1: Thêm mới
    @GetMapping("/add")
    public String showAddForm(Model model) {
        model.addAttribute("dish", new Dish());
        return "dish-add";
    }

    @PostMapping("/add")
    public String processAddDish(@ModelAttribute("dish") Dish dish) {
        return "success";
    }

    // API 2: Mở form chỉnh sửa
    @GetMapping("/edit")
    public String showEditForm(Model model) {
        model.addAttribute("dish", new Dish("Trà sữa", "Đồ uống"));
        return "dish-edit";
    }

    @PostMapping("/edit")
    public String processEditDish(@ModelAttribute("dish") Dish dish) {
        System.out.println("Đang cập nhật món: " + dish.getName());
        return "success";
    }

    // API 3: Mở trang tìm kiếm
    @GetMapping("/search")
    public String showSearchPage() {
        return "dish-search";
    }
}
