
package com.example.crudSpringBootdemo.repositry;

import java.util.List;
import java.util.Optional;

import org.springframework.data.jpa.repository.JpaRepository;

import com.example.crudSpringBootdemo.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long> {

    Optional<Student> findStudentByIdAndDeletedFalse(Long id);

    List<Student> findByDeletedFalse();
    
}
