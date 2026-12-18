package com.studentmangementsystem.studentmangementsystem.studentmanagement.stdservice;

import java.util.List;

import com.studentmangementsystem.studentmangementsystem.studentmanagement.entity.student;

public interface stdservice {

    public List<student> getAllstudent();

    public void savestudent(student student);

    public student getstudentById(int id);

    public void updatestudent(student student);

    public void deleteStudentById(int id);

}
