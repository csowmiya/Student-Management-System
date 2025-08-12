package net.sowm.sms.repository;

import org.springframework.data.jpa.repository.JpaRepository;

import net.sowm.sms.entity.Student;

public interface StudentRepository extends JpaRepository<Student, Long>{

}
