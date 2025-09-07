// package com;

// import java.io.IOException;
// import javax.servlet.ServletException;
// import javax.servlet.annotation.WebServlet;
// import javax.servlet.http.*;

// // @WebServlet("/wordcount")
// public class WordCountServlet extends HttpServlet {

//     private WordCountService service = new WordCountService();

//     protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
//         String input = request.getParameter("inputText");

//         int letters = service.LetterCount(input);
//         int numbers = service.NumberCount(input);
//         int spaces = service.SpaceCount(input);
//         response.setContentType("text/html");
// response.getWriter().println("<!DOCTYPE html>");
// response.getWriter().println("<html lang='en'>");
// response.getWriter().println("<head>");
// response.getWriter().println("<meta charset='UTF-8'>");
// response.getWriter().println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
// response.getWriter().println("<title>Word Count Results</title>");
// response.getWriter().println("<link href='https://fonts.googleapis.com/css2?family=Montserrat:wght@400;500;700&display=swap' rel='stylesheet'>");
// response.getWriter().println("<style>");
// response.getWriter().println("body { font-family: 'Montserrat', sans-serif; background: linear-gradient(135deg, #141E30, #243B55); color: #fff; display: flex; justify-content: center; align-items: center; min-height: 100vh; margin:0; }");
// response.getWriter().println(".container { background-color: #1c1c1c; padding: 40px 50px; border-radius: 20px; box-shadow: 0 20px 40px rgba(0,0,0,0.5); max-width: 500px; width: 100%; text-align: center; }");
// response.getWriter().println("h2 { color: #ff3d00; margin-bottom: 30px; }");
// response.getWriter().println(".result-card { background: #2c2c2c; padding: 20px; border-radius: 15px; box-shadow: 0 8px 20px rgba(0,0,0,0.3); text-align: left; margin-bottom: 20px; font-weight: 500; }");
// response.getWriter().println("a { display: inline-block; margin-top: 15px; color: #ff3d00; text-decoration: none; font-weight: 600; }");
// response.getWriter().println("a:hover { text-decoration: underline; }");
// response.getWriter().println("</style>");
// response.getWriter().println("</head>");
// response.getWriter().println("<body>");
// response.getWriter().println("<div class='container'>");
// response.getWriter().println("<h2>Word Count Results</h2>");
// response.getWriter().println("<div class='result-card'><b>Input:</b> " + input + "</div>");
// response.getWriter().println("<div class='result-card'>Letters: " + letters + "</div>");
// response.getWriter().println("<div class='result-card'>Numbers: " + numbers + "</div>");
// response.getWriter().println("<div class='result-card'>Spaces: " + spaces + "</div>");
// response.getWriter().println("<a href='index.html'>Try Another</a>");
// response.getWriter().println("</div>");
// response.getWriter().println("</body>");
// response.getWriter().println("</html>");

     
//     }
// }
package com;

import java.io.IOException;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.*;

public class WordCountServlet extends HttpServlet {

    private WordCountService service = new WordCountService();

    protected void doPost(HttpServletRequest request, HttpServletResponse response) throws ServletException, IOException {
        String input = request.getParameter("inputText");

        int letters = service.LetterCount(input);
        int numbers = service.NumberCount(input);
        int spaces = service.SpaceCount(input);

        response.setContentType("text/html");
        response.getWriter().println("<!DOCTYPE html>");
        response.getWriter().println("<html lang='en'>");
        response.getWriter().println("<head>");
        response.getWriter().println("<meta charset='UTF-8'>");
        response.getWriter().println("<meta name='viewport' content='width=device-width, initial-scale=1.0'>");
        response.getWriter().println("<title>Word Count Results</title>");
        response.getWriter().println("<link href='https://fonts.googleapis.com/css2?family=Montserrat:wght@400;500;700&display=swap' rel='stylesheet'>");
        response.getWriter().println("<style>");
        response.getWriter().println("body { font-family: 'Montserrat', sans-serif; background: linear-gradient(135deg, #0f2027, #203a43, #2c5364); color: #fff; display: flex; justify-content: center; align-items: center; min-height: 100vh; margin:0; }");
        response.getWriter().println(".container { background-color: #1b1b1b; padding: 40px 50px; border-radius: 25px; box-shadow: 0 25px 50px rgba(0,0,0,0.7); max-width: 500px; width: 100%; text-align: center; }");
        response.getWriter().println("h2 { color: #ff6b6b; margin-bottom: 30px; font-size: 2rem; letter-spacing: 1px; }");
        response.getWriter().println(".result-card { background: linear-gradient(145deg, #2c2c2c, #3a3a3a); padding: 20px; border-radius: 15px; box-shadow: 0 10px 25px rgba(0,0,0,0.4); text-align: left; margin-bottom: 20px; font-weight: 500; transition: transform 0.3s; }");
        response.getWriter().println(".result-card:hover { transform: translateY(-5px); box-shadow: 0 15px 30px rgba(0,0,0,0.6); }");
        response.getWriter().println("a { display: inline-block; margin-top: 20px; color: #ff6b6b; text-decoration: none; font-weight: 600; padding: 10px 25px; border-radius: 50px; background: #2c2c2c; box-shadow: 0 8px 20px rgba(0,0,0,0.5); transition: all 0.3s; }");
        response.getWriter().println("a:hover { transform: translateY(-3px); box-shadow: 0 12px 25px rgba(0,0,0,0.6); background: #ff6b6b; color: #fff; }");
        response.getWriter().println("</style>");
        response.getWriter().println("</head>");
        response.getWriter().println("<body>");
        response.getWriter().println("<div class='container'>");
        response.getWriter().println("<h2>Word Count Results</h2>");
        response.getWriter().println("<div class='result-card'><b>Input:</b> " + input + "</div>");
        response.getWriter().println("<div class='result-card'>Letters: " + letters + "</div>");
        response.getWriter().println("<div class='result-card'>Numbers: " + numbers + "</div>");
        response.getWriter().println("<div class='result-card'>Spaces: " + spaces + "</div>");
        response.getWriter().println("<a href='index.html'>Try Another</a>");
        response.getWriter().println("</div>");
        response.getWriter().println("</body>");
        response.getWriter().println("</html>");
    }
}
