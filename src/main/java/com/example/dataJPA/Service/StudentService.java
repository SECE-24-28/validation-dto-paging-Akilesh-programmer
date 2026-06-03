package com.example.dataJPA.Service;

import com.example.dataJPA.dto.StudentDto;
import com.example.dataJPA.Model.Student;
import com.example.dataJPA.Repository.StudentRepo;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import java.util.List;


@Service
public class StudentService {
    @Autowired
    private StudentRepo studentRepository;
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    //    public Student getStudentById(Integer id){
//        Optional<Student> studentOptional = studentRepository.findById(id);
//        if(studentOptional.isPresent()){
//            return studentOptional.get();
//        }
//        return new Student();
//    }
//    public String addStudent(Student student){
//        studentRepository.save(student);
//        return "Student added successfully";
//    }
    public String updateStudent(Student student) {
        studentRepository.save(student);
        return "Student updated successfully";
    }
    public String deleteStudentById(Integer id){
        studentRepository.deleteById(id);
        return "Student deleted successfully";
    }
    public String deleteAllStudents(){
        studentRepository.deleteAll();
        return "All students deleted successfully";
    }
    public List<Student> findStudentsByName(String name){
        return studentRepository.findByName(name);
    }
    public List<Student> findStudentsByTech(String tech){
        return studentRepository.findByTech(tech);
    }
    public List<Student> findStudentsByGender(String gender){
        return studentRepository.findByGender(gender);
    }
    public List<Student>findStudentsByGenderAndTech(String  gender,String tech){
        return studentRepository.findByGenderAndTech(gender,tech);
    }
    public List<Student>findStudentsByNameAndTech(String name,String tech){
        return studentRepository.findByNameAndTech(name,tech);
    }
    public List<Student>findStudentsByGenderTech(String  gender,String tech){
        return studentRepository.findByGenderTech(gender,tech);
    }
    public List<Student>findStudentsByNameTech(String  name,String tech){
        return studentRepository.findByNameTech(name,tech);
    }
    public List<Student>findUsingName(String name){
        return studentRepository.findUsingName(name);
    }
    public StudentDto getStudentById(Integer id){
        Student student=studentRepository.findById(id).orElseThrow(()->new IllegalArgumentException("Student not found"));
        return convertToStudentDto(student);
    }
    public StudentDto convertToStudentDto(Student student){
        StudentDto studentDto = new StudentDto();
        studentDto.setName(student.getName());
        studentDto.setTech(student.getTech());
        studentDto.setGender(student.getGender());
        studentDto.setEmail(student.getEmail());
        return studentDto;
    }
    public Student convertToStudent(StudentDto studentDto){
        Student student=new Student();
        student.setName(studentDto.getName());
        student.setTech(studentDto.getTech());
        student.setGender(studentDto.getGender());
        student.setEmail(studentDto.getEmail());
        return student;
    }
    public StudentDto addStudent(StudentDto studentDto){
        Student student=studentRepository.save(convertToStudent(studentDto));
        return convertToStudentDto(student);
    }
    public Page<Student> findStudentsByPage(Integer page, Integer size){
        return studentRepository.findAll(PageRequest.of(page,size));
    }
}