package backend;

import jakarta.servlet.http.HttpSession;
import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.*;
import org.springframework.web.server.ResponseStatusException;

import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/internships")
@CrossOrigin(
    origins = {
        "http://localhost:5500",
        "http://127.0.0.1:5500"
    },
    allowCredentials = "true"
)
public class InternshipController {

    private final InternshipRepository internshipRepository;

    public InternshipController(InternshipRepository internshipRepository) {
        this.internshipRepository = internshipRepository;
    }

    // Show all internships
    @GetMapping("/all")
    public List<Internship> getAllInternships() {
        return internshipRepository.findAll();
    }

    // Add internship (Admin only)
    @PostMapping("/add")
    public Map<String, String> addInternship(
            @RequestBody Internship internship,
            HttpSession session) {

        AppSession user = (AppSession) session.getAttribute("user");

        if (user == null || !"ADMIN".equals(user.getRole())) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "Only admin can add internships."
            );
        }

        internshipRepository.save(internship);

        return Map.of("message", "Internship added successfully!");
    }

    // Delete internship (Admin only)
    @DeleteMapping("/{id}")
    public Map<String, String> deleteInternship(
            @PathVariable String id,
            HttpSession session) {

        AppSession user = (AppSession) session.getAttribute("user");

        if (user == null || !"ADMIN".equals(user.getRole())) {
            throw new ResponseStatusException(
                HttpStatus.FORBIDDEN, "Only admin can delete internships."
            );
        }

        if (!internshipRepository.existsById(id)) {
            throw new ResponseStatusException(
                HttpStatus.NOT_FOUND, "Internship not found."
            );
        }

        internshipRepository.deleteById(id);

        return Map.of("message", "Internship deleted successfully!");
    }
}
