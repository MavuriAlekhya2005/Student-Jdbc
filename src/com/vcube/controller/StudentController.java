
package com.vcube.controller;

import com.vcube.dao.StudentDAO;
import com.vcube.model.Student;

public class StudentController
{
    public static void main(String[] args)
    {
        StudentDAO sd = new StudentDAO();

        // INSERT USING PREPARED STATEMENT
        Student s = new Student();

        s.setStno(4);
        s.setStname("Alekhya");
        s.setMarks(99);

        String status = sd.insertStudent(s);

        if(status.equals("success"))
        {
            System.out.println("row inserted successfully");
        }
        else
        {
            System.out.println("something went wrong!!!");
        }

        // GET ALL STUDENTS
        System.out.println("All students:");
        sd.getAllStudent();

        // UPDATE BY ID
        Student s1 = new Student();

        s1.setStname("Alekhya");
        s1.setMarks(95);

        System.out.println("Update: " + sd.updateStudentById(4, s1));

        // INSERT USING CALLABLE STATEMENT
        Student s2 = new Student();

        s2.setStno(5);
        s2.setStname("Bobby");
        s2.setMarks(100);

        System.out.println("Procedure insert: " + sd.insertStudentProcedure());

//        public class StudentController
//        {
//            public static void main(String[] args)
//            {
//                StudentDAO sd = new StudentDAO();
//
//                sd.insertStudentProcedure();
//
//                sd.readStudent();
//            }
//        }
        // GET STUDENT BY ID
        System.out.println("Student by ID:");
        sd.getStudentById(4);

        // READ ALL USING CALLABLE STATEMENT//
        //for exceuteing  comment all the lines execept these theree lines
       // Student sd = new Student();
        System.out.println("Callable statement records:");
        sd.readStudent();

        // GET MARKS USING IN AND OUT
        // Student sd = new Student();
        System.out.println("Get marks:");
        sd.getMarksById(4);

        // DELETE BY ID
        // System.out.println("Delete: " + sd.deleteStudentById(5));
    }
}
