package com.example.demo.controller;

import com.example.demo.model.Student;
import com.example.demo.repository.StudentRepository;
import com.example.demo.dto.ApiResponse;
import com.example.demo.dto.StudentRequest;

import org.springframework.web.bind.annotation.*;
import org.springframework.http.ResponseEntity;
import org.springframework.data.domain.*;

import jakarta.validation.Valid;

import java.util.*;

@CrossOrigin(origins = "*") // Temporary only, allow any website to call this API
@RestController
@RequestMapping("/students")
public class StudentController {

    private final StudentRepository studentRepository;

    public StudentController(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    // Get all student
    @GetMapping
    public ResponseEntity<ApiResponse<?>> getAllStudents(
            @RequestParam(defaultValue = "1") int pageNo,
            @RequestParam(defaultValue = "5") int pageSize) {

        Pageable pageable = PageRequest.of(pageNo - 1, pageSize, Sort.by("createdAt").descending());
        Page<Student> pageResult = studentRepository.findAll(pageable);

        Map<String, Object> result = new HashMap<>();
        result.put("content", pageResult.getContent());       // ✅ list of students
        result.put("pageNo", pageNo);                         // ✅ current page (1-based)
        result.put("pageSize", pageSize);                     // ✅ items per page
        result.put("totalPages", pageResult.getTotalPages()); // ✅ total page count
        result.put("totalElements", pageResult.getTotalElements()); // ✅ total items

        return ResponseEntity.ok(
            new ApiResponse<>(true, "Students retrieved successfully", result)
        );
    }

    // Get student by ID
    @GetMapping("/search")
    public ResponseEntity<ApiResponse<List<Student>>> searchStudents(
            @RequestParam(required = false) String name,
            @RequestParam(required = false) Long studentId) {

        List<Student> students = new ArrayList<>();

        if (name != null && !name.trim().isEmpty()) {
            students = studentRepository.findByNameContainingIgnoreCase(name);
        } else if (studentId != null) {
            students = studentRepository.findByStudentId(studentId);
        } else {
            return ResponseEntity.badRequest().body(
                new ApiResponse<>(false, "Please provide either name or studentId", null)
            );
        }

        if (students.isEmpty()) {
            return ResponseEntity.ok(
                new ApiResponse<>(false, "No students found", students)
            );
        }

        return ResponseEntity.ok(
            new ApiResponse<>(true, "Student(s) found successfully", students)
        );
    }

    // Add new student
    @PostMapping
    public ResponseEntity<ApiResponse<Student>> createStudent(@Valid @RequestBody StudentRequest request) {
        Student student = new Student(request.getName(), request.getStudentId());
        Student saved = studentRepository.save(student);

        return ResponseEntity.ok(
            new ApiResponse<>(true, "Student created successfully", saved)
        );
    }

    // Update student by ID
    @PutMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> updateStudent(
            @PathVariable Long id,
            @Valid @RequestBody StudentRequest request) {

        return studentRepository.findById(id)
            .map(existing -> {
                existing.setName(request.getName());
                existing.setStudentId(request.getStudentId());
                Student updated = studentRepository.save(existing);

                return ResponseEntity.ok(
                    new ApiResponse<>(true, "Student updated successfully", updated)
                );
            })
            .orElseGet(() -> ResponseEntity.badRequest().body(
                new ApiResponse<>(false, "Student not found with id " + id, null)
            ));
    }

    //Delete student
    @DeleteMapping("/{id}")
    public ResponseEntity<ApiResponse<Student>> deleteStudent(@PathVariable Long id) {
        return studentRepository.findById(id)
            .map(existing -> {
                Student deletedStudent = new Student();
                deletedStudent.setId(existing.getId());
                deletedStudent.setName(existing.getName());
                deletedStudent.setStudentId(existing.getStudentId());
                deletedStudent.setCreatedAt(existing.getCreatedAt());
                deletedStudent.setUpdatedAt(existing.getUpdatedAt());

                studentRepository.delete(existing);

                return ResponseEntity.ok(
                    new ApiResponse<>(true, "Student deleted successfully", deletedStudent)
                );
            })
            .orElseGet(() -> ResponseEntity.status(404).body(
                new ApiResponse<>(false, "Student not found with id " + id, null)
            ));
    }
}
