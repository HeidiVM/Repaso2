/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/JSP_Servlet/Servlet.java to edit this template
 */
package ec.edu.uta.grupo3.grupo04.servlet;

import java.io.IOException;
import java.io.PrintWriter;
import jakarta.servlet.ServletException;
import jakarta.servlet.annotation.WebServlet;
import jakarta.servlet.http.HttpServlet;
import jakarta.servlet.http.HttpServletRequest;
import jakarta.servlet.http.HttpServletResponse;
import java.net.URLDecoder;
import java.util.HashMap;
import java.util.Map;
import java.util.logging.Level;
import java.util.logging.Logger;
import org.json.JSONArray;
import ec.edu.uta.grupo3.grupo04.utils.ApiCliente;

/**
 *
 * @author user
 */
@WebServlet(name = "SvEstudiantes1", urlPatterns = {"/SvEstudiantes1"})
public class SvEstudiantes1 extends HttpServlet {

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
            out.println("<title>Servlet SvEstudiantes1</title>");
            out.println("</head>");
            out.println("<body>");
            out.println("<h1>Servlet SvEstudiantes1 at " + request.getContextPath() + "</h1>");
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
        response.getWriter().print("Funciona");
        
        JSONArray estudiantes = ApiCliente.getEstudiante();
        request.getSession().setAttribute("estudiantes", estudiantes);
        
        //redirigir 
        
        response.sendRedirect(request.getContextPath()+ "/index.jsp");
        
        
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
           // throws ServletException, IOException
    {
      boolean ok = false;
        try {
            ok = ApiCliente.crearEstudiante(request.getParameter("ced_est"),
                    request.getParameter("nom_est"),
                    request.getParameter("ape_est"),
                    request.getParameter("dir_est"),
                   request.getParameter("tel_est"));
            
if (ok) {
                JSONArray estudiantes = ApiCliente.getEstudiante();
                request.getSession(true).setAttribute("estudiantes", estudiantes);
            }        response.sendRedirect(request.getContextPath()+"/index.jsp");
        } catch (Exception e) {
            System.out.println("Error" + e);
        }
        
      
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
protected void doDelete(HttpServletRequest request, HttpServletResponse response) {
    try {
        boolean ok = ApiCliente.eliminarEstudiante(request.getParameter("ced_est"));

        response.setStatus(ok ? HttpServletResponse.SC_OK : HttpServletResponse.SC_BAD_REQUEST);
        response.setContentType("application/json");
        response.getWriter().write("{\"message\":\"" + (ok ? "Eliminado correctamente" : "Error al eliminar") + "\"}");
        
    } catch (Exception e) {
       
    }
}

        @Override
protected void doPut(HttpServletRequest request, HttpServletResponse response) throws IOException {
    request.setCharacterEncoding("UTF-8");

    // Leer el cuerpo de la petición
    String body = request.getReader().lines().reduce("", (acc, line) -> acc + line);

    // Parsear parámetros tipo application/x-www-form-urlencoded
    Map<String, String> params = new HashMap<>();
    for (String pair : body.split("&")) {
        String[] keyValue = pair.split("=");
        if (keyValue.length == 2) {
            params.put(keyValue[0], URLDecoder.decode(keyValue[1], "UTF-8"));
        }
    }

    boolean ok = ApiCliente.actualizarEstudiante(
            params.get("ced_est"),
            params.get("nom_est"),
            params.get("ape_est"),
            params.get("dir_est"),
            params.get("tel_est")
    );

    response.setStatus(ok ? HttpServletResponse.SC_OK : HttpServletResponse.SC_BAD_REQUEST);
}
    }
    

    
