<%-- 
    Document   : editar
    Created on : 10 nov. 2025, 11:31:36
    Author     : USER
--%>

<%@page contentType="text/html" pageEncoding="UTF-8"%>
<!DOCTYPE html>
<html>
    <head>
        <meta http-equiv="Content-Type" content="text/html; charset=UTF-8">
        <title>JSP Page</title>
        <script type="text/javascript" >
             function actualizarEstudiante(event) {
                  event.preventDefault();
                 const form = event.target;
                 const data = new URLSearchParams(new FormData(form));
            
                fetch("<%= request.getContextPath()%>/SvEstudiantes1", {
                    method: "PUT"  ,  
                    headers:{"Content-Type": "application/x-www-form-urlencoded"},
                    body: data.toString()
                })
                .then(response => {
                    if (response.ok) {
                        window.location.href = "<%= request.getContextPath()%>/SvEstudiantes1";
                    } else {
                        alert("Error al momento de eliminar");
                    }
                })
                .catch(error => {
                    console.log("Error en delete:", error);
                    alert("Ocurrió un error al intentar eliminar el estudiante");
                });
            }
        
        </script>
    </head>
    <body>
        
        
        <h2>Editar Estudiante</h2>
        <form onsubmit="actualizarEstudiante(event)">
        <p><label>Cédula:  </label><input name="ced_est" value="<%= request.getParameter("ced_est") %>" required =""></p>
     <p><label>Nombre:  </label><input name="nom_est" value="<%= request.getParameter("nom_est") %>" required =""></p>
      <p><label>Apellido  </label><input name="ape_est" value="<%= request.getParameter("ape_est") %>" required =""></p>
       <p><label>Direccion  </label><input name="dir_est" value="<%= request.getParameter("dir_est") %>" required =""></p>
        <p><label>Teléfono  </label><input name="tel_est" value="<%= request.getParameter("tel_est") %>" required =""></p>
       <button type="submit">Guardar</button>
       </form>
    </body>
</html>
