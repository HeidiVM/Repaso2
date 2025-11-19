/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ec.edu.uta.grupo3.grupo04.servlet;

import com.google.gson.Gson;
import ec.edu.uta.grupo3.grupo04.daos.EstudianteDAO;
import ec.edu.uta.grupo3.grupo04.models.Estudiante;
import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.io.BufferedReader;
import java.util.List;

/**
 *
 * @author user
 */
@WebServlet(name = "SvEstudiante", urlPatterns = {"/api/estudiante"})
public class SvEstudiante extends HttpServlet {

    private EstudianteDAO dao = new EstudianteDAO();
    Gson gson = new Gson();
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
            /* TODO output your page here. You may use following sample code. */
            out.println("<!DOCTYPE html>");
            out.println("<html>");
            out.println("<head>");
            out.println("<title>Servlet SvEstudiante</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SvEstudiante at " + request.getContextPath() + "</h1>");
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

        List<Estudiante> lista = dao.listar();

        response.setContentType("application/json");
        response.getWriter().print(gson.toJson(lista));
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
       
        
         BufferedReader reader =request.getReader();
         Estudiante e = gson.fromJson(reader, Estudiante.class);
         dao.agregar(e);
         
         response.setContentType("application/json");
         response.getWriter().print("(valor:OK)");
        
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

    
    @Override
    public void doPut(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
        BufferedReader reader = request.getReader();
        Estudiante e = gson.fromJson(reader, Estudiante.class);
        boolean actualizado = dao.actualizarEstudiante(e);
        response.setContentType("application/json");
        response.getWriter().print("actualiado" + actualizado);
        
    }
    
    @Override
    public void doDelete(HttpServletRequest request, HttpServletResponse response)
            throws ServletException, IOException{
       String cedula = request.getParameter("ced_est");
       boolean eliminar = dao.eliminar(cedula);
       
        response.setContentType("application/json");
        response.getWriter().print("eliminado" + eliminar);
        
    }
}
