package com.om.dao;

import java.sql.*;
import java.util.ArrayList;
import java.util.List;

import com.om.beans.StudentBean;
public class StudentDao {
	
public static int save(StudentBean bean){
	int status=0;
	try{
		Connection con=DB.getCon();
		PreparedStatement ps=con.prepareStatement("insert into fee_student(name,email,sex,course,fee,paid,due,address,contact) values(?,?,?,?,?,?,?,?,?)");
		ps.setString(1,bean.getName());
		ps.setString(2,bean.getEmail());
		ps.setString(3,bean.getSex());
		ps.setString(4,bean.getCourse());
		ps.setInt(5,bean.getFee());
		ps.setInt(6,bean.getPaid());
		ps.setInt(7,bean.getDue());
		ps.setString(8,bean.getAddress());
		ps.setString(9,bean.getContact());
		status=ps.executeUpdate();
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	return status;
}
public static int update(StudentBean bean){	
	int status=0;
	try{
		Connection con=DB.getCon();
		PreparedStatement ps=con.prepareStatement("update fee_student set name=?,email=?,sex=?,course=?,fee=?,paid=?,due=?,address=?,contact=? where rollno=?");
		ps.setString(1,bean.getName());
		ps.setString(2,bean.getEmail());
		ps.setString(3,bean.getSex());
		ps.setString(4,bean.getCourse());
		ps.setInt(5,bean.getFee());
		ps.setInt(6,bean.getPaid());
		ps.setInt(7,bean.getDue());
		ps.setString(8,bean.getAddress());
		ps.setString(9,bean.getContact());
		ps.setInt(10,bean.getRollno());
		status=ps.executeUpdate();
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	return status;
}	
public static int delete(int rollno){
	int status=0;
	try{
		Connection con=DB.getCon();
		PreparedStatement ps=con.prepareStatement("delete from fee_student where rollno=?");
		ps.setInt(1,rollno);
		status=ps.executeUpdate();
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	return status;
}
public static int deleteByName(String name){
	int status=0;
	try{
		Connection con=DB.getCon();
		PreparedStatement ps=con.prepareStatement("delete from student where name=?");
		ps.setString(1,name);
		status=ps.executeUpdate();
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	return status;
}

public static List<StudentBean> getAllRecords(){
	List<StudentBean> list=new ArrayList<StudentBean>();
	try{
		Connection con=DB.getCon();
		PreparedStatement ps=con.prepareStatement("select * from fee_student");
		ResultSet rs=ps.executeQuery();
		while(rs.next()){
			StudentBean bean=new StudentBean();
			bean.setRollno(rs.getInt(1));
			bean.setName(rs.getString(2));
			bean.setEmail(rs.getString(3));
			bean.setSex(rs.getString(4));
			bean.setCourse(rs.getString(5));
			bean.setFee(rs.getInt(6));
			bean.setPaid(rs.getInt(7));
			bean.setDue(rs.getInt(8));
			bean.setAddress(rs.getString(9));
			bean.setContact(rs.getString(10));
			bean.setRegistrationDate(rs.getDate(11));
			list.add(bean);
		}
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	
	return list;
}
public static List<StudentBean> getDues(){
	List<StudentBean> list=new ArrayList<StudentBean>();
	try{
		Connection con=DB.getCon();
		PreparedStatement ps=con.prepareStatement("select * from fee_student where due>0");
		ResultSet rs=ps.executeQuery();
		while(rs.next()){
			StudentBean bean=new StudentBean();
			bean.setRollno(rs.getInt(1));
			bean.setName(rs.getString(2));
			bean.setEmail(rs.getString(3));
			bean.setSex(rs.getString(4));
			bean.setCourse(rs.getString(5));
			bean.setFee(rs.getInt(6));
			bean.setPaid(rs.getInt(7));
			bean.setDue(rs.getInt(8));
			bean.setAddress(rs.getString(9));
			bean.setContact(rs.getString(10));
			bean.setRegistrationDate(rs.getDate(11));
			list.add(bean);
		}
		con.close();
	}catch(Exception ex){System.out.println(ex);}
	
	return list;
}

public static StudentBean getRecordByRollno(int rollno) {
    StudentBean student = null;
    try {
        Connection con = DB.getCon();
        String sql = "SELECT * FROM fee_student WHERE rollno = ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setInt(1, rollno);
        ResultSet rs = ps.executeQuery();
        
        if (rs.next()) {
            student = new StudentBean(
                rs.getInt("rollno"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("sex"),
                rs.getString("course"),
                rs.getInt("fee"),
                rs.getInt("paid"),
                rs.getInt("due"),
                rs.getString("address"),
                rs.getString("contact"),
                rs.getDate("registration_date"));
        }
        
        con.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return student;
}

public static List<StudentBean> getRecordsByName(String name) {
    List<StudentBean> students = new ArrayList<>();
    try {
        Connection con = DB.getCon();
        String sql = "SELECT * FROM fee_student WHERE name LIKE ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + name + "%");
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            StudentBean student = new StudentBean(
                rs.getInt("rollno"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("sex"),
                rs.getString("course"),
                rs.getInt("fee"),
                rs.getInt("paid"),
                rs.getInt("due"),
                rs.getString("address"),
                rs.getString("contact"),
                rs.getDate("registration_date"))
            ;
            students.add(student);
        }
        
        con.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return students;
}

public static List<StudentBean> getRecordsByCourse(String course) {
    List<StudentBean> students = new ArrayList<>();
    try {
        Connection con = DB.getCon();
        String sql = "SELECT * FROM fee_student WHERE course LIKE ?";
        PreparedStatement ps = con.prepareStatement(sql);
        ps.setString(1, "%" + course + "%");
        ResultSet rs = ps.executeQuery();
        
        while (rs.next()) {
            StudentBean student = new StudentBean(
                rs.getInt("rollno"),
                rs.getString("name"),
                rs.getString("email"),
                rs.getString("sex"),
                rs.getString("course"),
                rs.getInt("fee"),
                rs.getInt("paid"),
                rs.getInt("due"),
                rs.getString("address"),
                rs.getString("contact"),
                rs.getDate("registration_date")
            );
            students.add(student);
        }
        
        con.close();
    } catch (SQLException e) {
        e.printStackTrace();
    }
    return students;
}

}