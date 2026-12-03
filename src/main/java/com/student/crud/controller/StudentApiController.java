package com.student.crud.controller;

import com.student.crud.model.Student;
import com.student.crud.repository.StudentRepository;
import jakarta.validation.Valid;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

import java.net.URI;
import java.util.HashMap;
import java.util.List;
import java.util.Map;

@RestController
@RequestMapping("/api/students")
public class StudentApiController {

    private final StudentRepository studentRepository;

    public StudentApiController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // GET /api/students                 -> all students (200)
    // GET /api/students?name=John       -> filtered by name (200)
    @GetMapping
    public List<Student> getStudents(@RequestParam(required = false) String name) {
        if (name != null && !name.isBlank()) {
            return studentRepository.findByNameContainingIgnoreCase(name.trim());
        }
        return studentRepository.findAll();
    }

    // GET /api/students/statistics -> statistics endpoint (200)
    @GetMapping("/statistics")
    public ResponseEntity<?> getStatistics() {
        Map<String, Object> stats = new HashMap<>();
        stats.put("totalCustomers", studentRepository.count());
        stats.put("contributorStudentId", "73740");
        return ResponseEntity.ok(stats);
    }

    // GET /api/students/{id} -> one student (200, or 404)
    @GetMapping("/{id}")
    public Student getStudent(@PathVariable Long id) {
        return findOrThrow(id);
    }

    // POST /api/students -> create (201, or 400 on invalid body)
    @PostMapping
    public ResponseEntity<Student> createStudent(@Valid @RequestBody Student student) {
        student.setId(null); // the server always generates the ID
        Student saved = studentRepository.save(student);
        return ResponseEntity.created(URI.create("/api/students/" + saved.getId())).body(saved);
    }

    // PUT /api/students/{id} -> update (200, 404, or 400)
    @PutMapping("/{id}")
    public Student updateStudent(@PathVariable Long id, @Valid @RequestBody Student student) {
        Student existing = findOrThrow(id);
        existing.setName(student.getName());
        existing.setEmail(student.getEmail());
        existing.setCourse(student.getCourse());
        return studentRepository.save(existing);
    }

    // DELETE /api/students/{id} -> delete (204, or 404)
    @DeleteMapping("/{id}")
    public ResponseEntity<Void> deleteStudent(@PathVariable Long id) {
        findOrThrow(id);
        studentRepository.deleteById(id);
        return ResponseEntity.noContent().build();
    }

    private Student findOrThrow(Long id) {
        return studentRepository.findById(id)
                .orElseThrow(() -> new StudentNotFoundException(id));
    }
}
