<%-- 
    Document   : index
    Created on : 27 oct 2025, 12:28:26 p. m.
    Author     : user
--%>

<%@page import="org.json.JSONObject"%>
 
<% 

if(request.getSession(false)== null || 
request.getSession(false).getAttribute("estudiantes") == null){
    response.sendRedirect(request.getContextPath()+"/SvEstudiantes1");
    return;
}



%>


<%@page import="org.json.JSONObject"%>
<%@page import="org.json.JSONArray"%>
<%@page contentType="text/html" pageEncoding="UTF-8"%>

<%
if (request.getSession(false) == null || request.getSession(false).getAttribute("estudiantes") == null) {
    response.sendRedirect(request.getContextPath() + "/SvEstudiantes1");
    return;
}
JSONArray estudiantes = (JSONArray) session.getAttribute("estudiantes");
%>

<!DOCTYPE html>
<html>
<head>
    <meta charset="UTF-8">
    <title>Gestión de Estudiantes</title>
    <style>
        body { font-family: Arial; margin: 20px; }
        table { width: 100%; border-collapse: collapse; }
        th, td { padding: 8px; border: 1px solid #ccc; text-align: center; }
        button { padding: 6px 10px; margin: 2px; cursor: pointer; }

        /* Modal base */
        .modal {
            display: none;
            position: fixed;
            z-index: 1000;
            left: 0; top: 0; width: 100%; height: 100%;
            background-color: rgba(0,0,0,0.6);
        }
        .modal-content {
            background-color: white;
            margin: 8% auto;
            padding: 20px;
            border-radius: 8px;
            width: 400px;
            text-align: left;
        }
        .modal-header { font-size: 20px; margin-bottom: 10px; }
        .close { float: right; font-size: 20px; cursor: pointer; color: red; }
        label { display: block; margin-top: 10px; }
        input { width: 100%; padding: 6px; }
    </style>

    <script>
    // ====== MODAL CONTROL =======
    function openModal(id) {
        document.getElementById(id).style.display = 'block';
    }
    function closeModal(id) {
        document.getElementById(id).style.display = 'none';
    }

    // ====== ELIMINAR ESTUDIANTE ======
    function confirmarEliminar(cedula) {
        if (confirm("¿Está seguro de eliminar al estudiante " + cedula + "?")) {
            fetch("<%= request.getContextPath()%>/SvEstudiantes1?ced_est=" + cedula, {
    method: "DELETE"
})
.then(r => {
    if (r.ok) window.location.href = "<%= request.getContextPath()%>/SvEstudiantes1";
    else alert("Error al eliminar");
})
.catch(e => alert("Error: " + e));

        }
    }

    // ====== CREAR ESTUDIANTE ======
    function crearEstudiante(event) {
        event.preventDefault();
        const form = event.target;
        const data = new URLSearchParams(new FormData(form));

        fetch("<%= request.getContextPath()%>/SvEstudiantes1", {
            method: "POST",
            headers: { "Content-Type": "application/x-www-form-urlencoded" },
            body: data.toString()
        })
        .then(r => {
            if (r.ok) {
                closeModal('modalCrear');
                window.location.reload();
            } else alert("Error al crear estudiante");
        })
        .catch(e => alert("Error: " + e));
    }

    // ====== EDITAR ESTUDIANTE ======
    function abrirModalEditar(ced, nom, ape, dir, tel) {
        document.getElementById("ced_est_e").value = ced;
        document.getElementById("nom_est_e").value = nom;
        document.getElementById("ape_est_e").value = ape;
        document.getElementById("dir_est_e").value = dir;
        document.getElementById("tel_est_e").value = tel;
        openModal('modalEditar');
    }

    function actualizarEstudiante(event) {
        event.preventDefault();
        const form = event.target;
        const data = new URLSearchParams(new FormData(form));

        fetch("<%= request.getContextPath()%>/SvEstudiantes1", {
    method: "PUT",
    headers: { "Content-Type": "application/x-www-form-urlencoded" },
    body: data.toString()
})
.then(r => {
    if (r.ok) {
        closeModal('modalEditar');
        window.location.href = "<%= request.getContextPath()%>/SvEstudiantes1";
    } else alert("Error al actualizar estudiante");
})

        .catch(e => alert("Error: " + e));
    }
    </script>
</head>

<body>
   
<%
    String mensaje = (String) session.getAttribute("mensaje");
    if (mensaje != null) {
%>
        <script>
            alert("<%= mensaje %>");
        </script>
<%
        session.removeAttribute("mensaje"); 
    }
%>
    <h1>Listado de Estudiantes </h1>
    <h3>Buscar estudiante por cédula</h3>

<input type="text" id="txtCedulaBuscar" 
       placeholder="Ingrese la cédula"
       inputmode="numeric"
       pattern="[0-9]*"
       oninput="this.value = this.value.replace(/[^0-9]/g, '');" />

<button onclick="buscarPorCedula()">Buscar</button>

<script>
function buscarPorCedula() {
    const ced = document.getElementById("txtCedulaBuscar").value.trim();
    if (ced === "") {
        alert("Ingrese una cédula");
        return;
    }

    // Llamamos a un nuevo servlet: /SvBuscar
    window.location.href = "<%= request.getContextPath() %>/SvBuscar?ced_est=" + ced;
}
</script>
<br><br>
<button onclick="window.location.href='<%=request.getContextPath()%>/SvEstudiantes1'">
    Ver todos
</button>



    <button onclick="openModal('modalCrear')">➕ Crear Estudiante</button>
    <br><br>

    <table>
        <tr>
            <th>#</th><th>Cédula</th><th>Nombre</th><th>Apellido</th>
            <th>Dirección</th><th>Teléfono</th><th colspan="2">Acciones</th>
        </tr>

        <%
        if (estudiantes != null) {
            for (int i = 0; i < estudiantes.length(); i++) {
                JSONObject e = estudiantes.getJSONObject(i);
        %>
        <tr>
            <td><%= i+1 %></td>
            <td><%= e.optString("ced_est") %></td>
            <td><%= e.optString("nom_est") %></td>
            <td><%= e.optString("ape_est") %></td>
            <td><%= e.optString("dir_est") %></td>
            <td><%= e.optString("tel_est") %></td>
            <td><button type="button" onclick="abrirModalEditar(
                '<%= e.optString("ced_est") %>',
                '<%= e.optString("nom_est") %>',
                '<%= e.optString("ape_est") %>',
                '<%= e.optString("dir_est") %>',
                '<%= e.optString("tel_est") %>'
            )">✏️ Editar</button></td>
            <td><button type="button" onclick="confirmarEliminar('<%= e.optString("ced_est")%>')">🗑 Eliminar</button></td>
        </tr>
        <%
            }
        }
        %>
    </table>

    <!-- 🔸 MODAL CREAR -->
    <div id="modalCrear" class="modal">
        <div class="modal-content">
            <span class="close" onclick="closeModal('modalCrear')">&times;</span>
            <div class="modal-header">Crear Estudiante</div>
            <form onsubmit="crearEstudiante(event)">
                <label>Cédula:</label><input name="ced_est" required>
                <label>Nombre:</label><input name="nom_est" required>
                <label>Apellido:</label><input name="ape_est" required>
                <label>Dirección:</label><input name="dir_est" required>
                <label>Teléfono:</label><input name="tel_est" required>
                <br><br>
                <button type="submit">Guardar</button>
            </form>
        </div>
    </div>

    <!-- 🔸 MODAL EDITAR -->
    <div id="modalEditar" class="modal">
        <div class="modal-content">
            <span class="close" onclick="closeModal('modalEditar')">&times;</span>
            <div class="modal-header">Editar Estudiante</div>
            <form onsubmit="actualizarEstudiante(event)">
                <label>Cédula:</label><input id="ced_est_e" name="ced_est" readonly>
                <label>Nombre:</label><input id="nom_est_e" name="nom_est" required>
                <label>Apellido:</label><input id="ape_est_e" name="ape_est" required>
                <label>Dirección:</label><input id="dir_est_e" name="dir_est" required>
                <label>Teléfono:</label><input id="tel_est_e" name="tel_est" required>
                <br><br>
                <button type="submit">Actualizar</button>
            </form>
        </div>
    </div>
</body>
</html>
