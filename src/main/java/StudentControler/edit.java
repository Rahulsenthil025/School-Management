package StudentControler;

import java.io.IOException;

import SchoolEntity.Students;
import SchoolService.StudentService;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/edit")

public class edit extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		int id = Integer.parseInt(req.getParameter("id"));
		String name = req.getParameter("name");
		int age = Integer.parseInt(req.getParameter("age"));

		Students student = new Students();
		student.setId(id);
		student.setName(name);
		student.setAge(age);

		StudentService service = new StudentService();
		int result = service.update(student);

		// Set message attribute
		if (result > 0) {
			req.setAttribute("message", "Student Updated  Successfully!");
		} else {
			req.setAttribute("message", "Failed to update Student!");
		}

		// Forward to index.jsp
		RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
		rd.forward(req, resp);

	}
}
