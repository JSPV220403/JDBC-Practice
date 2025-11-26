package jdbcPractice;
import java.sql.*;
import java.time.LocalDate;

public class Main {
	public static void main(String args[]) throws SQLException {
		String url="jdbc:mysql://localhost:3306/practice2";
		String pwd="jspv";
		String uName="root";
		Connection conn=null;
		
		try {
			conn = DriverManager.getConnection(url, uName, pwd);
	
		}catch(Exception e) {
			System.out.println(e);
			return;
		}
		
		
		//String s= "show tables"; list tables
		
		//String s= "select * from attendance";
		
		String s="";
		s= "select * from Attendance where attendance_date=?";
		
		
//		LocalDate dt= LocalDate.parse("2024-05-01");
//		//System.out.print(dt); 
//		java.sql.Date date= Date.valueOf(dt);
//		
//		PreparedStatement stmt= conn.prepareStatement(s);
//		stmt.setDate(1, date);
		ResultSet rs; //stmt.executeQuery();
		
		
//		
//		while(rs.next()) {
//			System.out.print(rs.getInt("attendance_id")+" ");
//			System.out.print(rs.getInt("student_id")+" ");
//			System.out.print(rs.getDate("attendance_date")+" ");
//			System.out.println(rs.getString("status"));
//		}
//		
		s= "select first_name from students where first_name like ?";
		PreparedStatement stmt1= conn.prepareStatement(s);
		stmt1.setString(1, "%h%");
		rs= stmt1.executeQuery();
		
		while(rs.next()) {
			System.out.println(rs.getString("first_name"));
		}
	}
}
