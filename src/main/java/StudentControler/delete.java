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

@WebServlet("/delete")
public class delete extends HttpServlet {
	@Override
	protected void doPost(HttpServletRequest req, HttpServletResponse resp) throws ServletException, IOException {

		int id = Integer.parseInt(req.getParameter("id"));

		Students student = new Students();
		student.setId(id);

		StudentService Service = new StudentService();
		int status = Service.remove(student);
		if (status > 0) {
			req.setAttribute("message", "This Student Id was Deleted Successfully");
		} else {
			req.setAttribute("message", "Failed to Delete the  Student!");
		}

		RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
		rd.forward(req, resp);

	}

}
