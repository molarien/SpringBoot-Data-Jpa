package org.example.services;

import org.example.dto.DtoStudent;
import org.example.dto.DtoStudentIU;
import org.example.entities.Student;

import java.util.List;

public interface IStudentService {


    public DtoStudent saveStudent(DtoStudentIU student);

    public List<DtoStudent> getAllStudents();

    public DtoStudent getStudentById(Integer id);

    public void deleteStudent(Integer id);

    public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU);

}
