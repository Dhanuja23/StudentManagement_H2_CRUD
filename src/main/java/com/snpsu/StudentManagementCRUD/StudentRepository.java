package com.snpsu.StudentManagementCRUD;

import org.springframework.data.jpa.repository.JpaRepository;
//JPA helps to connect to the database and perform operations

//it helps with lot oof built-in methods that are used for CRUD operations
public interface StudentRepository extends JpaRepository<Student,Long> {

}
