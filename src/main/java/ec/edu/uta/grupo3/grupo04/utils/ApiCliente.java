/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package ec.edu.uta.grupo3.grupo04.utils;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URI;
import java.net.URL;
import java.net.http.HttpClient;
import java.net.http.HttpRequest;
import java.net.http.HttpResponse;
import java.net.http.HttpResponse.BodyHandlers;
import org.json.JSONArray;

/**
 *
 * @author user
 */
public class ApiCliente {
    
    private static final String API_URL = "http://localhost:8080/Grupo04/api/estudiante";
    private static final HttpClient HTTP = HttpClient.newHttpClient();
    
     public static JSONArray getEstudiante() {
        try {
            URL url = new URL(API_URL);
            HttpURLConnection conn = (HttpURLConnection) url.openConnection();
            conn.setRequestMethod("GET");
            conn.setRequestProperty("Accept", "application/json");
            
            InputStreamReader lector = new InputStreamReader(conn.getInputStream(), "UTF-8");
            BufferedReader br = new BufferedReader(lector);
            StringBuilder sb = new StringBuilder();
            
            String linea;
            while ((linea = br.readLine()) != null) {
                sb.append(linea);
                System.out.println(linea); // imprimir línea por línea
            }
            
            br.close();
            lector.close();
            conn.disconnect();
            
            return new JSONArray(sb.toString());
            
        } catch (Exception e) {
            System.out.println("Error al llamar a la API: " + e.getMessage());
            e.printStackTrace();
        }
        return null;
    }
     
     public static boolean crearEstudiante(String cedula, String nombre, String apellido, String direccion, String telefono){
        try {
String jsonBody = String.format(
    "{ \"ced_est\": \"%s\", \"nom_est\": \"%s\", \"ape_est\": \"%s\", \"dir_est\": \"%s\", \"tel_est\": \"%s\" }",
    cedula, nombre, apellido, direccion, telefono
);
          
            //HttpRequest req = (HttpRequest) HttpRequest.newBuilder(new URI (API_URL))
                    HttpRequest req = HttpRequest.newBuilder()
                            .uri(new URI(API_URL))
                    .header("Content-Type", "application/x-www-form-urlencoded")
                    .POST(HttpRequest.BodyPublishers.ofString(jsonBody))
                    .build();
            
                    HttpResponse<String> resp = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
                    
                    return (resp.statusCode()== 200);
        } catch (Exception e) {
            return false;
        }
    }
     
     public static boolean actualizarEstudiante(String cedula, String nombre, String apellido, String direccion, String telefono){
        try {
String jsonBody = String.format(
    "{ \"ced_est\": \"%s\", \"nom_est\": \"%s\", \"ape_est\": \"%s\", \"dir_est\": \"%s\", \"tel_est\": \"%s\" }",
    cedula, nombre, apellido, direccion, telefono
);
          
            //HttpRequest req = (HttpRequest) HttpRequest.newBuilder(new URI (API_URL))
                    HttpRequest req = HttpRequest.newBuilder()
                            .uri(new URI(API_URL))
                    .header("Content-Type", "application/json")
.PUT(HttpRequest.BodyPublishers.ofString(jsonBody))

                    .build();
            
                    HttpResponse<String> resp = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
                    
                    return (resp.statusCode()== 200 || resp.statusCode()== 204);
        } catch (Exception e) {
            e.printStackTrace();
            return false;
        }
    }
     
     public static boolean eliminarEstudiante(String cedula) {
        String url = API_URL + "?ced_est=" + cedula;

        try {
            HttpRequest req = HttpRequest.newBuilder(URI.create(url))
                    .DELETE()
                    .header("Accept", "application/json")
                    .build();
            HttpResponse<String> res = HTTP.send(req, HttpResponse.BodyHandlers.ofString());
            return (res.statusCode()) == 200;
        } catch (Exception ex) {
            return false;

        }

    }
}
