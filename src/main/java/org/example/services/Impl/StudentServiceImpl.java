package org.example.services.Impl;

import org.example.dto.DtoStudent;
import org.example.dto.DtoStudentIU;
import org.example.entities.Student;
import org.example.repository.StudentRepository;
import org.example.services.IStudentService;
import org.springframework.beans.BeanUtils;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.List;
import java.util.Optional;

@Service
public class StudentServiceImpl implements IStudentService {

    @Autowired
    private StudentRepository studentRepository;


    @Override
    public DtoStudent saveStudent(DtoStudentIU dtoStudentIU) {
        DtoStudent response = new DtoStudent();
        Student student = new Student();
        BeanUtils.copyProperties(dtoStudentIU, student);

        Student dbStudent = studentRepository.save(student);
        BeanUtils.copyProperties(dbStudent, response);
        return response;

    }

    @Override
    public List<DtoStudent> getAllStudents() {
        
        List<DtoStudent> dtoList = new ArrayList<>();
        List<Student> studentList = studentRepository.findAllStudents();

        for (Student student : studentList) {
            DtoStudent dto = new DtoStudent();
            BeanUtils.copyProperties(student, dto);
            dtoList.add(dto);
        }
        
        return dtoList;
    }

    @Override
    public DtoStudent getStudentById(Integer id) {
        DtoStudent dto = new DtoStudent();
        Optional<Student> studentOptional = studentRepository.findById(id);

        if(studentOptional.isPresent()){ // veri var mı
            Student dbStudent = studentOptional.get();

            BeanUtils.copyProperties(dbStudent, dto);
        }
        return dto;

    }



    @Override
    public void deleteStudent(Integer id) {

        Optional<Student> optional = studentRepository.findById(id);
        if(optional.isPresent()){
            studentRepository.delete(optional.get());
        }

    }

    @Override
    public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU) {

        DtoStudent dto = new DtoStudent();

        Optional<Student> optional = studentRepository.findById(id);

        if(optional.isPresent()){
            Student dbStudent = optional.get();

            dbStudent.setFirstName(dtoStudentIU.getFirstName());
            dbStudent.setLastName(dtoStudentIU.getLastName());
            dbStudent.setBirthOfDate(dtoStudentIU.getBirthOfDate());

            Student updatedStudent = studentRepository.save(dbStudent);

            BeanUtils.copyProperties(updatedStudent,dto);

            return dto;

        }
        return null;

    }


}
