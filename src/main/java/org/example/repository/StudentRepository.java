package org.example.repository;

import org.example.entities.Student;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface StudentRepository extends JpaRepository<Student, Integer> {

//Student: Bu repository hangi tabloya/entity sınıfına hizmet edecek?
//Integer: Bu entity sınıfının @Id (Primary Key) alanının veri tipi nedir?


                                   // HQL : nativeQuery = false -> Sınıflar
                                   // SQL : nativeQuery = true -> DB columnları
    @Query(value = "from Student", nativeQuery = false)
    List<Student> findAllStudents();




}
