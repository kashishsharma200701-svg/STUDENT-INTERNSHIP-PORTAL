package backend;

import com.google.api.client.googleapis.auth.oauth2.GoogleIdToken;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;

@RestController
@RequestMapping("/api/auth")
@CrossOrigin(
    origins = {
        "http://127.0.0.1:5500",
        "http://localhost:5500"
    },
    allowCredentials = "true"
)
public class GoogleAuthController {

    private final GoogleTokenVerifier tokenVerifier;

    public GoogleAuthController(GoogleTokenVerifier tokenVerifier) {
        this.tokenVerifier = tokenVerifier;
    }

    @PostMapping("/google")
    public ResponseEntity<?> googleLogin(
            @RequestBody Map<String, String> request,
            HttpServletRequest httpRequest) {

        try {
            String credential = request.get("credential");

            if (credential == null || credential.isBlank()) {
                return ResponseEntity.badRequest()
                        .body(Map.of("message", "Google credential is required."));
            }

            GoogleIdToken.Payload payload =
                    tokenVerifier.verifyToken(credential);

            String email = payload.getEmail();

            if (!Boolean.TRUE.equals(payload.getEmailVerified())) {
                return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                        .body(Map.of("message", "Google email is not verified."));
            }

            String role = "STUDENT";

            if ("kashishsharma200701@gmail.com".equalsIgnoreCase(email)) {
                role = "ADMIN";
            }

            HttpSession oldSession = httpRequest.getSession(false);

            if (oldSession != null) {
                oldSession.invalidate();
            }

            HttpSession newSession = httpRequest.getSession(true);
            newSession.setAttribute("user", new AppSession(email, role));

            return ResponseEntity.ok(Map.of(
                    "name", payload.get("name") == null ? "" : payload.get("name"),
                    "email", email,
                    "role", role,
                    "message", "Google login verified successfully."
            ));

        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.UNAUTHORIZED)
                    .body(Map.of("message", "Google login verification failed."));
        }
    }
}