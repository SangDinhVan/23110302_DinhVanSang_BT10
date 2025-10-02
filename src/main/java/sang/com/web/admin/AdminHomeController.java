package sang.com.web.admin;

import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.GetMapping;

@Controller
public class AdminHomeController {
    @GetMapping("/admin")
    public String adminHome(Model model) {
        model.addAttribute("title", "Trang chủ Admin");
        return "admin/home";
    }
}
