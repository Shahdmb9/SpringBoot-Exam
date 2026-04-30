package org.example.exam2.Controller;


import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exam2.ApiResponse.ApiResponse;
import org.example.exam2.Model.Student;
import org.example.exam2.Service.StudentService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/student")
@RequiredArgsConstructor
public class StudentController {

    private final StudentService studentService;


    @GetMapping("/get")
    public ResponseEntity<?> getStudents(){
        if(studentService.getStudents().isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No students found"));
        return ResponseEntity.status(200).body(studentService.getStudents());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addStudent(@RequestBody @Valid Student student, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(studentService.addStudent(student))
            return ResponseEntity.status(200).body(new ApiResponse("Student added"));
        return ResponseEntity.status(400).body(new ApiResponse("Student already exist"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateStudent(@PathVariable String id,@RequestBody Student student,Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(studentService.updateStudent(id,student))
            return ResponseEntity.status(200).body(new ApiResponse("Student updated"));
        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteStudent(@PathVariable String id){
        if(studentService.deleteStudent(id))
            return ResponseEntity.status(200).body(new ApiResponse("Student deleted"));
        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }

    @GetMapping("/get-by-name/{name}")
    public ResponseEntity<?> getByName(@PathVariable String name){
        if(studentService.getStudentByName(name) != null)
            return ResponseEntity.status(200).body(studentService.getStudentByName(name));
        return ResponseEntity.status(400).body(new ApiResponse("Student not found"));
    }

    @GetMapping("/get-by-major/{major}")
    public ResponseEntity<?> getByMajor(@PathVariable String major){
        if(studentService.getStudentsByMajor(major).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No student in this major"));
        return ResponseEntity.status(200).body(studentService.getStudentsByMajor(major));

    }

}
