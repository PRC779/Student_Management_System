package com.studentmangementsystem.studentmangementsystem.studentmanagement.repo;

import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.studentmangementsystem.studentmangementsystem.studentmanagement.entity.student;

@Repository
public interface stdrepo extends JpaRepository<student, Integer> {

}
