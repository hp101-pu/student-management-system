package com.harsh.student_management.service;

import com.harsh.student_management.entity.Student;
import com.harsh.student_management.exception.StudentNotFoundException;
import com.harsh.student_management.repository.StudentRepository;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.List;
import java.util.Optional;

@Service
public class StudentService {
    @Autowired
    private StudentRepository studentRepository;
    public List<Student> getAllStudents(){
        return studentRepository.findAll();
    }
    public Student getStudentById(Long id){
        Optional<Student> student= studentRepository.findById(id);
        if(student.isEmpty())
            throw new StudentNotFoundException("Student not found with id:"+id);
        return student.get();
    }
    public Student createStudent(Student student) {
        return studentRepository.save(student);
    }
    public Student updateStudent(Long id, Student updatedStudent) {
        Student existing = getStudentById(id);
        existing.setFirstName(updatedStudent.getFirstName());
        existing.setLastName(updatedStudent.getLastName());
        existing.setEmail(updatedStudent.getEmail());
        existing.setPhoneNumber(updatedStudent.getPhoneNumber());
        existing.setCourse(updatedStudent.getCourse());
        existing.setCgpa(updatedStudent.getCgpa());
        return studentRepository.save(existing);
    }
    public void deleteStudent(Long id) {
        getStudentById(id);// to check if it exists else exception thrown
        studentRepository.deleteById(id);
    }


}
