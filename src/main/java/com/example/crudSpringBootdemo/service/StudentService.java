package com.example.crudSpringBootdemo.service;


import org.springframework.stereotype.Component;
import org.springframework.stereotype.Service;

import com.example.crudSpringBootdemo.entity.Student;
import com.example.crudSpringBootdemo.repositry.StudentRepository;

import java.util.List;
import java.util.Optional;
@Service
public class StudentService {
 private StudentRepository studentRepository;

    public StudentService(StudentRepository studentRepository) {
        this.studentRepository = studentRepository;
    }

    public Student createStudent(Student studentReq) {
        studentReq.setDeleted(false);
        Student studentResp = studentRepository.save(studentReq);
        return studentResp;
    }

    public Student getStudent(Long id) {
        Optional<Student> studentResp = studentRepository.findStudentByIdAndDeletedFalse(id);

        if(studentResp.isPresent()) {
            return studentResp.get();
        }

        return null;
    }

    public List<Student> getAllStudent() {
        List<Student> studentList = studentRepository.findByDeletedFalse();
        return studentList;
    }


    public Student updateStudent(Long id, Student studentReq) {
        Optional<Student> existingStudent = studentRepository.findStudentByIdAndDeletedFalse(id);

        if(existingStudent.isEmpty()) {
            return null;
        }

        Student studentToSave = existingStudent.get();

        studentToSave.setName(studentReq.getName());
        studentToSave.setRollNo(studentReq.getRollNo());
        studentToSave.setSubject(studentReq.getSubject());
        studentToSave.setEmail(studentReq.getEmail());
        studentToSave.setAge(studentReq.getAge());
        studentToSave.setDeleted(false);

        return studentRepository.save(studentToSave);
    }

    public Boolean deleteStudent(Long id) {
        Boolean isStudent = studentRepository.existsById(id);

        if(!isStudent) return false;

        studentRepository.deleteById(id);

        return true;
    }
    public boolean deletestudsoftly(Long id){
        Optional<Student>existingstudent=studentRepository.findStudentByIdAndDeletedFalse(id);
        if(existingstudent.isEmpty()){
            return false;
        }
        Student studenttosave=existingstudent.get();
        studenttosave.setDeleted(true);
        studentRepository.save(studenttosave);
        return true;
    }
}

