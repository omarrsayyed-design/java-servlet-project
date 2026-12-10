
import java.io.IOException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;

@WebServlet("/hello")
public class HelloServlet extends HttpServlet {

    @Override
    protected void doGet(HttpServletRequest request,
                         HttpServletResponse response)
                         throws IOException {

        response.setContentType("text/html");

        response.getWriter().println(
            "<h1>Hello World!</h1>"
        );
        response.getWriter().println(
            "<p>This is my first Java Servlet.</p>"
        );
            
        response.getWriter().println(
    "<p>Server time: " + java.time.LocalDateTime.now() + "</p>"
        
        );
    }
}
