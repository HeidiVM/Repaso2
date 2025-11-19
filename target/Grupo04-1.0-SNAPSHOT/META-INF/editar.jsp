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
        <script type="text/javascript">
            function actualizarEstudiante(event) {
                event.preventDefault();
                const form = event.target;
                const data = new URLSearchParams(new FormData(form));
                fetch("<%= request.getContextPath() %>/SvEstudiante?" + data.toString(),
                        {
                            method: "PUT",
                           // headers: {"Content-Type", "application/x-www-form-urlencoded"}
                            // body: data.toString()
                        }).then(response => {
                    if (response.ok) {
                        window.location.href = "<%= request.getContextPath()%>/SvEstudiante";
                    } else {
                        alert("Error al editar al estudiante.");
                    }
                }).catch(error => {
                    console.log("Error en delete: ", error);
                });
            }

        </script>
    </head>
    <body>
        <h1>Editar</h1>
        <form onsubmit="actualizarEstudiante(event)">
            <p><label>Cedula: <input name="cedula" value="<%= request.getParameter("cedula")%>" readonly="true"></label></p>
            <p><label>Nombre: <input name="nombre" value="<%= request.getParameter("nombre")%>" required></label></p>
            <p><label>Apellido: <input name="apellido" value="<%= request.getParameter("apellido")%>" required></label></p>
            <p><label>Direccion: <input name="direccion" value="<%= request.getParameter("direccion")%>" required></label></p>
            <p><label>Telefono: <input name="telefono" value="<%= request.getParameter("telefono") %>" required></label></p>
            <button type="submit">Guardar</button>
        </form>
    </body>
</html>
