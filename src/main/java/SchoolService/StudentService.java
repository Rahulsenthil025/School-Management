package SchoolService;

import java.sql.Connection;
import java.sql.DriverManager;
import java.sql.PreparedStatement;
import java.sql.ResultSet;
import java.sql.SQLException;
import java.sql.Statement;
import java.util.ArrayList;
import java.util.List;

import SchoolEntity.Students;

public class StudentService {
	private static String url = "jdbc:postgresql://localhost:5432/SchoolManagement";
	private static String user = "postgres";
	private static String password = "123";
	public static Connection connection;
	static {
		try {
			Class.forName("org.postgresql.Driver");
			connection = DriverManager.getConnection(url, user, password);
		} catch (ClassNotFoundException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

	}

	public int save(Students student) {
		int result = 0;
		try {
			// Assuming table structure: students(id INT, name VARCHAR, age INT)
			PreparedStatement pstm = connection.prepareStatement("INSERT INTO students VALUES(?, ?, ?)");
			pstm.setInt(1, student.getId());
			pstm.setString(2, student.getName());
			pstm.setInt(3, student.getAge());

			result = pstm.executeUpdate();
		} catch (SQLException e) {
			e.printStackTrace();
		}
		return result;

	}

	public List<Students> fetchALL() {
		String sql = "SELECT * FROM students";
		List<Students> list = new ArrayList<>();

		try {
			Statement stm = connection.createStatement();
			ResultSet rs = stm.executeQuery(sql);

			while (rs.next()) {

				list.add(new Students(rs.getInt("id"), rs.getString("name"), rs.getInt("age")));
				
			}
		} catch (SQLException e) {
			e.printStackTrace();
		}

		return list; // ⚡ must not return null
	}

	public int update(Students student) {
		int result = 0;

		String sql = "UPDATE students set name=?, age=? where id=?";
		try {
			PreparedStatement pstm = connection.prepareStatement(sql);
			pstm.setString(1, student.getName());
			pstm.setInt(2, student.getAge());
			pstm.setInt(3, student.getId());
			result = pstm.executeUpdate();

		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}

		return result;

	}
	public int remove(Students student) {
		
		
		int result=0;
		String sql="DELETE from students where id=?";
		try {
			PreparedStatement pstm=connection.prepareStatement(sql);
			pstm.setInt(1,student.getId());
			result =pstm.executeUpdate();
		} catch (SQLException e) {
			// TODO Auto-generated catch block
			e.printStackTrace();
		}
		
		return result;
		
	}


}
