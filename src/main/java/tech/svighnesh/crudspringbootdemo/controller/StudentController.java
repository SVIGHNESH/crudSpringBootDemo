package tech.svighnesh.crudspringbootdemo.controller;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import tech.svighnesh.crudspringbootdemo.dto.CreateStudentRequestDTO;
import tech.svighnesh.crudspringbootdemo.dto.CreateStudentResponseDTO;
import tech.svighnesh.crudspringbootdemo.dto.UpdateStudentRequestDTO;
import tech.svighnesh.crudspringbootdemo.dto.UpdateStudentResponseDTO;
import tech.svighnesh.crudspringbootdemo.entity.Student;
import tech.svighnesh.crudspringbootdemo.service.StudentService;

import java.util.List;

@RestController
@RequestMapping("/api/students")
public class StudentController {

    private StudentService studentService;

    public StudentController(StudentService studentService) {
        this.studentService = studentService;
    }

    //crate Student
    @PostMapping
    public ResponseEntity<CreateStudentResponseDTO> createStudent(@RequestBody CreateStudentRequestDTO student) {
        return ResponseEntity.status(201).body(studentService.create(student));
    }

    @GetMapping("/{id}")
    public ResponseEntity<CreateStudentResponseDTO> getStudent(@PathVariable Long id) {
        System.out.println("In the Controller of the GetMapping");
        CreateStudentResponseDTO respStudent = studentService.getStudent(id);
        if (respStudent == null) {
            return ResponseEntity.status(HttpStatus.NOT_FOUND).body(respStudent);
        }

        return ResponseEntity.status(HttpStatus.OK).body(respStudent);


    }

    @GetMapping
    public ResponseEntity<List<CreateStudentResponseDTO>> getAllStudents() {
        List<CreateStudentResponseDTO> gotStudents = studentService.getAllStudents();
        if (gotStudents.isEmpty()) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(gotStudents);
    }

    @PutMapping("/{id}")
    public ResponseEntity<UpdateStudentResponseDTO> updateAStudent(@PathVariable long id,
                                                  @RequestBody UpdateStudentRequestDTO student) {
        UpdateStudentResponseDTO respStudent = studentService.updateAStudent(id, student);
        return ResponseEntity.status(HttpStatus.OK).body(respStudent);

    }

    @DeleteMapping("/{id}")
    public ResponseEntity<Boolean> deleteUpdate(@PathVariable long id) {
//        return ResponseEntity.status(HttpStatus.OK).body(studentService.deleteStudent(id));
        Boolean isDeleted = studentService.deleteStudent(id);
        if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body(isDeleted);

    }


    @PatchMapping("/soft-delete/{id}")
    public ResponseEntity<String> deleteStudentSoflty(@PathVariable long id){
        System.out.println("Got into the Soft Delete Controller ");
        Boolean isDeleted = studentService.deleteStudentSoftly(id);
         if (!isDeleted) {
            return ResponseEntity.notFound().build();
        }
        return ResponseEntity.status(HttpStatus.OK).body("Softly Deleted ");

    }

    @PatchMapping("/soft-delete")
    public ResponseEntity<String> deleteAll(){
        Boolean done = studentService.deleteAll();
        if(done){
            return ResponseEntity.ok("Nuked Everything");
        }
        else{
            return ResponseEntity.notFound().build();
        }
    }


}
