package com.studentmangementsystem.studentmangementsystem.studentmanagement.serviceimpl;

import java.util.List;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.stereotype.Service;

import com.studentmangementsystem.studentmangementsystem.studentmanagement.entity.student;
import com.studentmangementsystem.studentmangementsystem.studentmanagement.repo.stdrepo;
import com.studentmangementsystem.studentmangementsystem.studentmanagement.stdservice.stdservice;

@Service
public class serviceimpl implements stdservice {

    private final stdrepo repository;

    @Autowired
    public serviceimpl(stdrepo repository) {
        this.repository = repository;
    }

    @Override
    public List<student> getAllstudent() {
        return repository.findAll();
    }

    @Override
    public void savestudent(student student) {
        repository.save(student);
    }

    @Override
    public student getstudentById(int id) {
        return repository.findById(id).orElse(null);
    }
    
    @Override
    public void updatestudent(student student) {
        repository.save(student);
    }

    @Override
    public void deleteStudentById(int id) {
        repository.deleteById(id);
    }

}
