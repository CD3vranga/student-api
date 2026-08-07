package com.example.prac; 
 
import org.springframework.data.jpa.repository.JpaRepository; 
 
public interface StudentRepo extends JpaRepository<Student, String>{ 

 
}