package org.example.controller.impl;

import jakarta.validation.Valid;
import org.example.controller.IStudentController;
import org.example.dto.DtoStudent;
import org.example.dto.DtoStudentIU;
import org.example.services.IStudentService;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/rest/api/student")
public class StudentControllerImpl implements IStudentController {

    @Autowired
    private IStudentService studentService;



    @PostMapping(path = "/save")
    @Override
    public DtoStudent saveStudent(@RequestBody @Valid DtoStudentIU dtoStudentIU) {       //@RequestBody: Gelen JSON verisini (örneğin: {"firstName": "Ahmet", ...})
                                                                     // otomatik olarak bir Student Java nesnesine dönüştürür.
        return studentService.saveStudent(dtoStudentIU);
    }


    @GetMapping(path = "/list")
    @Override
    public List<DtoStudent> getAllStudents() {
        return studentService.getAllStudents();
    }

    @GetMapping(path = "/list/{id}")
    @Override
    public DtoStudent getStudentById(@PathVariable(name = "id") Integer id) {
        return studentService.getStudentById(id);
    }

    @DeleteMapping(path = "/delete/{id}")
    @Override
    public void deleteStudent(@PathVariable(name = "id") Integer id) {

        studentService.deleteStudent(id);

    }

    @PutMapping(path = "/update/{id}")
    @Override
    public DtoStudent updateStudent(@PathVariable(name = "id") Integer id,@RequestBody @Valid DtoStudentIU dtoStudentIU) {
        return studentService.updateStudent(id, dtoStudentIU);
    }


}
