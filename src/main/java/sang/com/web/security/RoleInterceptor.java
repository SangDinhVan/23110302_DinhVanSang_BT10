package sang.com.web.security;

import jakarta.servlet.http.*;
import org.springframework.stereotype.Component;
import org.springframework.web.servlet.HandlerInterceptor;

@Component
public class RoleInterceptor implements HandlerInterceptor {
    @Override
    public boolean preHandle(HttpServletRequest req, HttpServletResponse res, Object handler) throws Exception {
        String uri = req.getRequestURI();
        String role = (String) req.getSession().getAttribute("role");

        if (uri.startsWith("/admin") || uri.startsWith("/user")) {
            if (role == null) {
                res.sendRedirect("/login");
                return false;
            }
        }
        if (uri.startsWith("/admin") && !"ADMIN".equals(role)) {
            res.sendRedirect("/login");
            return false;
        }
        if (uri.startsWith("/user") && !"USER".equals(role)) {
            res.sendRedirect("/login");
            return false;
        }
        return true;
    }
}
