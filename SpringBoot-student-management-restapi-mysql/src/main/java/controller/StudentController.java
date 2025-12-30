package controller;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import model.StudentModel;
import service.StudentService;

@RestController
@RequestMapping("/students")
public class StudentController {

    @Autowired
    private StudentService studentService;

    //  CREATE
    @PostMapping
    public StudentModel createStudent(@RequestBody StudentModel student) {
        return studentService.saveStudent(student);
    }

    //  READ ALL
    @GetMapping
    public List<StudentModel> getAllStudents() {
        return studentService.getAllStudents();
    }

    //  READ BY ID
    @GetMapping("/{id}")
    public StudentModel getStudentById(@PathVariable Long id) {
        return studentService.getStudentById(id);
    }

    //  UPDATE
    @PutMapping("/{id}")
    public StudentModel updateStudent(
            @PathVariable Long id,
            @RequestBody StudentModel student) {
        return studentService.updateStudent(id, student);
    }

    // DELETE
    @DeleteMapping("/{id}")
    public String deleteStudent(@PathVariable Long id) {
        studentService.deleteStudent(id);
        return "Student deleted successfully";
    }
}
