
package backend;

import jakarta.servlet.http.HttpSession;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.util.Map;
import java.util.List;

@RestController
@RequestMapping("/api/students")
@CrossOrigin(
    origins = {
        "http://127.0.0.1:5500",
        "http://localhost:5500"
    },
    allowCredentials = "true"
)
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    @PostMapping("/register")
    public ResponseEntity<?> registerStudent(@RequestBody Student student) {

        if (student.getFullName() == null ||
            student.getEmail() == null ||
            student.getCourse() == null ||
            student.getCollege() == null ||
            student.getFullName().isBlank() ||
            student.getEmail().isBlank() ||
            student.getCourse().isBlank() ||
            student.getCollege().isBlank()) {

            return ResponseEntity.badRequest()
                    .body(Map.of("message", "Please fill all fields."));
        }

        if (studentRepository.existsByEmail(student.getEmail())) {
            return ResponseEntity.status(HttpStatus.CONFLICT)
                    .body(Map.of("message", "Email already registered."));
        }

        Student savedStudent = studentRepository.save(student);

        return ResponseEntity.status(HttpStatus.CREATED).body(savedStudent);
    }

    @GetMapping("/all")
    public ResponseEntity<?> getAllStudents(HttpSession session) {

        AppSession user = (AppSession) session.getAttribute("user");

        if (user == null || !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Admin access required."));
        }

        List<Student> students = studentRepository.findAll();

        return ResponseEntity.ok(students);
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> deleteStudent(
            @PathVariable String id,
            HttpSession session) {

        AppSession user = (AppSession) session.getAttribute("user");

        if (user == null || !"ADMIN".equals(user.getRole())) {
            return ResponseEntity.status(HttpStatus.FORBIDDEN)
                    .body(Map.of("message", "Admin access required."));
        }

        if (!studentRepository.existsById(id)) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND)
                    .body(Map.of("message", "Application not found."));
        }

        studentRepository.deleteById(id);

        return ResponseEntity.ok(
                Map.of("message", "Application deleted successfully.")
        );
    }
}
