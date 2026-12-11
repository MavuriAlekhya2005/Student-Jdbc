
package com.vcube.model;

public class Student
{
    private int stno;
    private String stname;
    private int marks;

    public Student()
    {
    }

    public Student(int no, String sn, int m)
    {
        this.stno = no;
        this.stname = sn;
        this.marks = m;
    }

    public int getStno()
    {
        return stno;
    }

    public void setStno(int stno)
    {
        this.stno = stno;
    }

    public String getStname()
    {
        return stname;
    }

    public void setStname(String stname)
    {
        this.stname = stname;
    }

    public int getMarks()
    {
        return marks;
    }

    public void setMarks(int marks)
    {
        this.marks = marks;
    }

    public String toString()
    {
        return stno + ":" + stname + ":" + marks;
    }
}
