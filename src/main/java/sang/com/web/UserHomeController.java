package sang.com.web;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class UserHomeController {
    @GetMapping("/user")
    public String userHome(Model model) {
        model.addAttribute("title", "Trang chủ User");
        return "user/home";
    }
}
