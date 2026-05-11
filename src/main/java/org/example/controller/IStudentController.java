package org.example.controller;

import org.example.dto.DtoStudent;
import org.example.dto.DtoStudentIU;


import java.util.List;

public interface IStudentController {

    public DtoStudent saveStudent(DtoStudentIU DtoStudentIU);

    public List<DtoStudent> getAllStudents();

    public DtoStudent getStudentById(Integer id);

    public void deleteStudent(Integer id);

    public DtoStudent updateStudent(Integer id, DtoStudentIU dtoStudentIU);
}
