/*
 * To change this license header, choose License Headers in Project Properties.
 * To change this template file, choose Tools | Templates
 * and open the template in the editor.
 */

import java.io.IOException;
import java.io.PrintWriter;
import javax.servlet.ServletException;
import javax.servlet.http.HttpServlet;
import javax.servlet.http.HttpServletRequest;
import javax.servlet.http.HttpServletResponse;

/**
 *
 * @author 24uad042
 */
public class NewServlet extends HttpServlet {

    /**
     * Processes requests for both HTTP <code>GET</code> and <code>POST</code>
     * methods.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
    protected void processRequest(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException {
        response.setContentType("text/html;charset=UTF-8");
        try (PrintWriter out = response.getWriter()) {
             String username=request.getParameter("username");
            String q1=request.getParameter("q1");
            String q2=request.getParameter("q2");
            String q3=request.getParameter("q3");
            String q4=request.getParameter("q4");
            String q5=request.getParameter("q5");
            String q6=request.getParameter("q6");
             int score=0;
            if("Paris".equals(q1)){
                score++;
            }
            if("John".equals(q2)){
                score++;
            }
            if("Red".equals(q3)){
                score++;
            }
            if("Vijay".equals(q4)){
                score++;
            }
            if("india is the most peaceful country and we can have more freedom".equals(q5)){
                score++;
            }
            if("ev vehicles are runs without fuel and fuel vehicles runs with fuel".equals(q6)){
                score++;
            }
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet NewServlet</title>");
            out.println("<h1> 1 " + q1 + "</h1>");
            out.println("<h1> 2 " + q2 + "</h1>");
            out.println("<h1> 3 " + q3 + "</h1>");
            out.println("<h1> 4 " + q4 + "</h1>");
            out.println("<h1> 5 " + q5 + "</h1>");
            out.println("<h1> 6 " + q6 + "</h1>");
            out.println("<h2>Result:s   5e</h2>");
            out.println("<h2>Name:"+username+"<br></h2>");
            out.println("<h2>score:"+score+"/6 </h2>");            
            out.println("</head>");
            out.println("<body>");
          
            out.println("</body>");
            out.println("</html>");
        }
    }

    // <editor-fold defaultstate="collapsed" desc="HttpServlet methods. Click on the + sign on the left to edit the code.">
    /**
     * Handles the HTTP <code>GET</code> method.
     *
     * @param request servlet request
     * @param response servlet response
     * @throws ServletException if a servlet-specific error occurs
     * @throws IOException if an I/O error occurs
     */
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

    /**
     * Returns a short description of the servlet.
     *
     * @return a String containing servlet description
     */
    @Override
    public String getServletInfo() {
        return "Short description";
    }// </editor-fold>

}