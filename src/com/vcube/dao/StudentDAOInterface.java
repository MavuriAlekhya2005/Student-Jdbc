package com.vcube.dao;

import com.vcube.model.Student;

public interface StudentDAOInterface
{
    public String insertStudent(Student s);
    public void getAllStudent();
    public String getStudentById(int stno);
    public String updateStudentById(int stno, Student s);
    public String deleteStudentById(int stno);

    public String insertStudentProcedure();
    public String readStudent();
    public String getMarksById(int stno);
}
