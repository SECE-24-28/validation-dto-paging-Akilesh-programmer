package com.example.dataJPA.Repository;

import com.example.dataJPA.Model.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;

import java.util.List;

public interface StudentRepo extends JpaRepository<Student,Integer> {
    public List<Student> findByName(String name);
    public List<Student> findByTech(String tech);
    public List<Student> findByGender(String gender);
    public List<Student> findByGenderAndTech(String gender, String tech);
    public List<Student> findByNameAndTech(String name,String tech);
    @Query(nativeQuery = true,value = "SELECT * FROM Student WHERE gender=:gender AND tech=:tech")
    public List<Student> findByGenderTech(@Param("gender")String gender, @Param("tech")String tech);
    @Query(nativeQuery = true,value = "SELECT * FROM Student WHERE name=:name AND tech=:tech")
    public List<Student> findByNameTech(@Param("name")String name, @Param("tech")String tech);
    @Query(value = "SELECT s FROM Student s WHERE s.name=:name")
    public List<Student>findUsingName(@Param("name")String name);
}