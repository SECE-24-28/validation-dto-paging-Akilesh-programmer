package com.example.dataJPA.Controller;

import com.example.dataJPA.dto.StudentDto;
import com.example.dataJPA.Model.Student;
import com.example.dataJPA.Service.StudentService;
import jakarta.validation.Valid;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.repository.query.Param;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/students")
public class StudentController {
    @Autowired
    private StudentService studentService;
    @GetMapping
    public List<Student>getAllStudents(){
        return studentService.getAllStudents();
    }
    //    @GetMapping("/{id}")
//    public Student getStudentByRollNo(@PathVariable Integer id){
//        return studentService.getStudentById(id);
//    }
//    @PostMapping
//    public String  addStudent(@Valid @RequestBody Student student){
//        return studentService.addStudent(student);
//    }
    @PutMapping
    public String  updateStudent(@Valid @RequestBody Student student){
        return studentService.updateStudent(student);
    }
    @DeleteMapping("/{id}")
    public String deleteStudentById(@PathVariable Integer id){
        return studentService.deleteStudentById(id);
    }
    @DeleteMapping
    public String deleteAllStudents(){
        return studentService.deleteAllStudents();
    }
    @GetMapping("/query/gender/tech")
    public List<Student>getStudentsByGenderAndTech(@Param("gender")String gender,@Param("tech") String tech){
        return studentService.findStudentsByGenderAndTech(gender,tech);
    }
    @GetMapping("/query/name/tech")
    public List<Student>getStudentsByNameAndTech(@Param("name") String name,@Param("tech") String tech){
        return studentService.findStudentsByNameAndTech(name,tech);
    }
    @GetMapping("/tech/{tech}")
    public List<Student>getStudentsByTech(@PathVariable String tech){
        return studentService.findStudentsByTech(tech);
    }
    @GetMapping("/name/{name}")
    public List<Student>getStudentsByName(@PathVariable String name){
        return studentService.findStudentsByName(name);
    }
    @GetMapping("/gender/{gender}")
    public List<Student>getStudentsByGender(@PathVariable String gender){
        return studentService.findStudentsByGender(gender);
    }
    @GetMapping("/filter/gender/tech")
    public List<Student>getStudentsByGenderTech(@Param("gender")String gender,@Param("tech") String tech){
        return studentService.findStudentsByGenderTech(gender,tech);
    }
    @GetMapping("/filter/name/tech")
    public List<Student>getStudentsByNameTech(@Param("name") String name,@Param("tech") String tech){
        return studentService.findStudentsByNameTech(name,tech);
    }
    @GetMapping("/search")
    public List<Student>getStudentsBySearch(@Param("name") String name){
        return studentService.findUsingName(name);
    }
    @GetMapping("/{id}")
    public StudentDto getStudentById(@PathVariable Integer id){
        return studentService.getStudentById(id);
    }
    @PostMapping
    public StudentDto addStudent(@Valid @RequestBody StudentDto studentDto){
        return studentService.addStudent(studentDto);
    }
    @GetMapping("/page")
    public Page<Student>getStudentsInPage(@Param("page") int page, @Param("size") int size){
        return studentService.findStudentsByPage(page,size);
    }

}