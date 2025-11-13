package StudentControler;

import SchoolEntity.Students;
import SchoolService.StudentService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import jakarta.servlet.RequestDispatcher;
import jakarta.servlet.ServletException;
import java.io.IOException;

@WebServlet("/register")
public class register extends HttpServlet {

    @Override
    protected void doPost(HttpServletRequest req, HttpServletResponse resp)
            throws ServletException, IOException {

        int id = Integer.parseInt(req.getParameter("id"));
        String name = req.getParameter("name");
        int age = Integer.parseInt(req.getParameter("age"));

        // Create student object
        Students student = new Students();
        student.setId(id);
        student.setName(name);
        student.setAge(age);

        // Save using service
        StudentService service = new StudentService();
        int status = service.save(student);

        // Set message attribute
        if (status > 0) {
            req.setAttribute("message", "Student Registered Successfully!");
        } else {
            req.setAttribute("message", "Failed to Register Student!");
        }

        // Forward to index.jsp
        RequestDispatcher rd = req.getRequestDispatcher("index.jsp");
        rd.forward(req, resp);
    }
}
