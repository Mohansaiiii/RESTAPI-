package com.abhi.LearningRestAPI.repository;

import com.abhi.LearningRestAPI.entity.Student;
import jakarta.transaction.Transactional;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Modifying;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

@Repository
public interface StudentRepository extends JpaRepository<Student,Long> {
    Student findByemail(String email);
    @Modifying
    @Transactional
    @Query(value="Delete from student where name=:name", nativeQuery =true)
    int deletebyname( @Param("name")String name);
}
