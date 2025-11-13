package StudentControler;


import java.io.IOException;
import java.io.PrintWriter;
import java.util.List;

import SchoolEntity.Students;
import SchoolService.StudentService;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/Display")
public class  Display extends HttpServlet {
    @Override
    protected void doGet(HttpServletRequest req, HttpServletResponse resp) throws IOException {
        resp.setContentType("text/html"); 
        PrintWriter writer = resp.getWriter();

        StudentService ss = new StudentService();
        List<Students> result = ss.fetchALL();

        writer.print("<html><head><title>All Students</title></head>"
                + "<body style='font-family:Arial; text-align:center;'>"
                + "<h1>Student Records</h1>"
                + "<table border='1' cellspacing='0' cellpadding='10' "
                + "style='margin:auto; border-collapse:collapse; width:60%; text-align:center;'>"
                + "<tr style='background:#4CAF50; color:white;'>"
                + "<th>ID</th><th>Name</th><th>Age</th><th style='width:150px;'>Actions</th>"); // reduce width

       


        if (result != null && !result.isEmpty()) {
        	for (Students s : result) {
        	    writer.print("<tr><td>" + s.getId() 
        	            + "</td><td>" + s.getName() 
        	            + "</td><td>" + s.getAge() 
        	            + "</td><td>"
        	            + "<form action='edit.jsp' method='get' style='display:inline;'>"
        	            + "<input type='hidden' name='id' value='" + s.getId() + "'>"
        	            + "<button type='submit' style='background-color:#4CAF50; color:white; border:none; padding:5px 10px; margin-right:5px; cursor:pointer; border-radius:4px;'>Edit</button>"
        	            + "</form>"
        	            + "<form action='delete.jsp' method='get' style='display:inline;'>"
        	            + "<input type='hidden' name='id' value='" + s.getId() + "'>"
        	            + "<button type='submit' style='background-color:#f44336; color:white; border:none; padding:5px 10px; cursor:pointer; border-radius:4px;'>Delete</button>"
        	            + "</form>"
        	            + "</td></tr>");
        	}


            
        } else {
            writer.print("<tr><td colspan='3'>No records found</td></tr>");
        }

        writer.print("</table>"
                + "<br><a href='index.jsp'>Back to Home</a>"
                + "</body></html>");
    }
}



