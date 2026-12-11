package com.vcube.dao;

import java.sql.CallableStatement;
import java.sql.Connection;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.Types;

import com.vcube.model.Student;
import com.vcube.utility.DBConnection;

public class StudentDAO implements StudentDAOInterface
{
    Connection con = null;
    String status = "fail";
 // 1. insert
    public String insertStudent(Student s)
    {
        try
        {
            con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement("insert into student values(?,?,?)");

            ps.setInt(1, s.getStno());
            ps.setString(2, s.getStname());
            ps.setInt(3, s.getMarks());

            int n = ps.executeUpdate();

            if(n > 0)
            {
                status = "success";
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }

        return status;
    }

    // 2. GET ALL STUDENTS USING PREPARED STATEMENT
    public void getAllStudent()
    {
        try
        {
            con = DBConnection.getConnection();

            PreparedStatement ps = con.prepareStatement("select * from student");

            ResultSet rs = ps.executeQuery();

            while(rs.next())
            {
                System.out.println(rs.getInt(1) + "," + rs.getString(2) + ":" + rs.getInt(3));
            }
        }
        catch(Exception e)
        {
            System.out.println(e);
        }
    }


    // 3. GET STUDENT BY ID

        public String getStudentById1(int stno)
     {
    try
    {
        con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("select * from student where stno=?");

        ps.setInt(1, stno);

        ResultSet rs = ps.executeQuery();

        int count = 0;

        while(rs.next())
        {
            count++;
        }

        if(count > 0)
        {
            status = "success";
        }
    }
    catch(Exception e)
    {
        System.out.println(e.getMessage());
    }

    return status;
}



    // 4. UPDATEstudent by id USING PREPARED STATEMENT

public String updateStudentById(int stno, Student s)
{
    try
    {
        con = DBConnection.getConnection();

        String st = this.getStudentById(stno);

        if(st.equals("success"))
        {
            PreparedStatement ps = con.prepareStatement("update student set sname=?, marks=? where stno=?");

            ps.setString(1, s.getStname());
            ps.setInt(2, s.getMarks());
            ps.setInt(3, stno);

            int n = ps.executeUpdate();

            if(n > 0)
            {
                status = "success";
            }
        }
    }
    catch(Exception e)
    {
        System.out.println(e.getMessage());
    }

    return status;
}


    // 5. DELETE USING PREPARED STATEMENT

public String deleteStudentById(int stno)
{
    try
    {
        con = DBConnection.getConnection();

        PreparedStatement ps = con.prepareStatement("delete from student where stno=?");

        ps.setInt(1, stno);

        int n = ps.executeUpdate();

        if(n > 0)
        {
            status = "success";
        }
    }
    catch(Exception e)
    {
        System.out.println(e.getMessage());
    }

    return status;
}

    // 7. INSERT USING CALLABLE STATEMENT
public String insertStudentProcedure1()
{
    try
    {
        con = DBConnection.getConnection();

        CallableStatement cs = con.prepareCall("{call new_procedure(?,?,?)}");

        cs.setInt(1, 8);
        cs.setString(2, "bbcc");
        cs.setInt(3, 100);

        cs.execute();
        cs.close();

        System.out.println("inserted");
    }
    catch(Exception e)
    {
        System.out.println(e.getMessage());
    }

    return null;
}
    // 8. READ ALL STUDENTS USING CALLABLE STATEMENT
    public String readStudent()
    {
    	try {
    	    Connection con = DBConnection.getConnection();

    	    CallableStatement cs =
    	        con.prepareCall("{ call readAllStudent() }");

    	    ResultSet rs = cs.executeQuery();

    	    while (rs.next()) {
    	        System.out.println(
    	            rs.getInt(1) + " : " +
    	            rs.getString(2) + " : " +
    	            rs.getInt(3)
    	        );
    	    }

    	} catch (Exception e) {
    	    System.out.println(e.getMessage());
    	   
    	}
    	 return null; 
    }


    // 9. GET MARKS USING IN AND OUT PARAMETERS
    

    
        public String getMarksById(int sno)
        {
            try
            {
                Connection con = DBConnection.getConnection();

                CallableStatement cs =
                    con.prepareCall("{call getMarks(?,?)}");

                cs.setInt(1, sno);

                cs.registerOutParameter(2, Types.INTEGER);

                cs.execute();

                int marks = cs.getInt(2);

                System.out.println(marks);
            }
            catch(Exception e)
            {
                System.out.println(e.getMessage());
            }

            return null;
        }

		@Override
		public String getStudentById(int stno) {
			// TODO Auto-generated method stub
			return null;
		}

		@Override
		public String insertStudentProcedure() {
			// TODO Auto-generated method stub
			return null;
		}

}