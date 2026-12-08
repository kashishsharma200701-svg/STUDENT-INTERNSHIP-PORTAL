package backend;

import jakarta.servlet.http.HttpSession;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/session")
@CrossOrigin(
    origins = {
        "http://127.0.0.1:5500",
        "http://localhost:5500"
    },
    allowCredentials = "true"
)
public class SessionController {

    @GetMapping("/me")
    public Map<String, Object> getCurrentUser(HttpSession session) {

        AppSession user = (AppSession) session.getAttribute("user");

        if (user == null) {
            return Map.of("loggedIn", false);
        }

        return Map.of(
            "loggedIn", true,
            "email", user.getEmail(),
            "role", user.getRole()
        );
    }

    @PostMapping("/logout")
    public Map<String, String> logout(HttpSession session) {
        session.invalidate();
        return Map.of("message", "Logged out successfully.");
    }
}
