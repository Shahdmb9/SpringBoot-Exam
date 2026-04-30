package org.example.exam2.Controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.example.exam2.ApiResponse.ApiResponse;
import org.example.exam2.Model.Student;
import org.example.exam2.Model.Teacher;
import org.example.exam2.Service.StudentService;
import org.example.exam2.Service.TeacherService;
import org.springframework.http.ResponseEntity;
import org.springframework.validation.Errors;
import org.springframework.web.bind.annotation.*;

@RestController
@RequestMapping("/api/v1/teacher")
@RequiredArgsConstructor
public class TeacherController {

    private final TeacherService teacherService;


    @GetMapping("/get")
    public ResponseEntity<?> getTeacher(){
        if(teacherService.getTeachers().isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No teachers found"));
        return ResponseEntity.status(200).body(teacherService.getTeachers());
    }

    @PostMapping("/add")
    public ResponseEntity<?> addTeacher(@RequestBody @Valid Teacher teacher, Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(teacherService.addTeacher(teacher))
            return ResponseEntity.status(200).body(new ApiResponse("Teacher added"));
        return ResponseEntity.status(400).body(new ApiResponse("Teacher already exist"));
    }

    @PutMapping("/update/{id}")
    public ResponseEntity<?> updateTeacher(@PathVariable String id,@RequestBody Teacher teacher,Errors errors){
        if(errors.hasErrors()){
            return ResponseEntity.status(400).body(errors.getFieldError().getDefaultMessage());
        }
        if(teacherService.updateTeacher(id,teacher))
            return ResponseEntity.status(200).body(new ApiResponse("Teacher updated"));
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }

    @DeleteMapping("/delete/{id}")
    public ResponseEntity<?> deleteTeacher(@PathVariable String id){
        if(teacherService.deleteTeacher(id))
            return ResponseEntity.status(200).body(new ApiResponse("Teacher deleted"));
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }

    @GetMapping("/get-by-id/{id}")
    public ResponseEntity<?> getById(@PathVariable String id){
        if(teacherService.getTeacherById(id) != null)
            return ResponseEntity.status(200).body(teacherService.getTeacherById(id));
        return ResponseEntity.status(400).body(new ApiResponse("Teacher not found"));
    }

    @GetMapping("/get-by-salary/{salary}")
    public ResponseEntity<?> getBySalary(@PathVariable double salary){
        if(teacherService.getTeachersBySalary(salary).isEmpty())
            return ResponseEntity.status(400).body(new ApiResponse("No teacher have more than this salary"));
        return ResponseEntity.status(200).body(teacherService.getTeachersBySalary(salary));

    }
}
