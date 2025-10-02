package sang.com.web;

import sang.com.domain.Role;
import sang.com.service.AuthService;
import jakarta.servlet.http.HttpSession;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Controller;
import org.springframework.ui.Model;
import org.springframework.web.bind.annotation.*;

@Controller
@RequiredArgsConstructor
public class AuthController {
    private final AuthService authService;

    @GetMapping("/login")
    public String loginPage(@RequestParam(value="error", required=false) String error, Model model) {
        model.addAttribute("error", error);
        return "auth/login";
    }

    @PostMapping("/login")
    public String doLogin(@RequestParam String username,
                          @RequestParam String password,
                          HttpSession session) {
        return authService.login(username, password)
                .map(u -> {
                    session.setAttribute("username", u.getUsername());
                    session.setAttribute("role", u.getRole().name());
                    if (u.getRole() == Role.ADMIN) return "redirect:/admin";
                    else return "redirect:/user";
                })
                .orElse("redirect:/login?error=Thông tin đăng nhập sai");
    }

    @GetMapping("/logout")
    public String logout(HttpSession session) {
        session.invalidate();
        return "redirect:/login";
    }

    @GetMapping("/")
    public String root(HttpSession session) {
        var role = (String) session.getAttribute("role");
        if ("ADMIN".equals(role)) return "redirect:/admin";
        if ("USER".equals(role)) return "redirect:/user";
        return "redirect:/login";
    }
}
