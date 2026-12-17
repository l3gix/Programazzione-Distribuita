package musiclibrary;


import java.io.IOException;
import java.io.PrintWriter;

import javax.inject.Inject;
import javax.servlet.ServletException;
import javax.servlet.annotation.WebServlet;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

@WebServlet("/songs")
public class SongsServlet extends HttpServlet {

    @Inject
    private Library library;

    protected void processRequest(HttpServletRequest request, HttpServletResponse response)  throws ServletException, IOException{

        response.setContentType("text/html;charset=UTF-8");

         PrintWriter out = response.getWriter();
         
        System.out.println("Library null? " + (library == null));
        out.println("<html>");
        out.println("<head><title>Music Library</title></head>");
        out.println("<body>");

        out.println("<h1>La mia libreria musicale</h1>");

        out.println("<table border='1'>");

        out.println("<tr>");
        out.println("<th>ID</th>");
        out.println("<th>Titolo</th>");
        out.println("<th>Artista</th>");
        out.println("</tr>");

        for (Song song : library.getAllSongs()) {

            out.println("<tr>");

            out.println("<td>" + song.getId() + "</td>");

            out.println("<td>" + escapeHtml(song.getTitle()) + "</td>");

            out.println("<td>" + escapeHtml(song.getArtist()) + "</td>");

            out.println("</tr>");
        }

        out.println("</table>");

        out.println("</body>");
        out.println("</html>");
    }

    private String escapeHtml(String value) {
        if (value == null) {
            return "";
        }

        return value.replace("&", "&amp;")
                    .replace("<", "&lt;")
                    .replace(">", "&gt;")
                    .replace("\"", "&quot;")
                    .replace("'", "&#39;");
    }
    
    
     @Override
    protected void doGet(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }

    /**
     * Handles the HTTP <code>POST</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    @Override
    protected void doPost(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        processRequest(request, response);
    }
}