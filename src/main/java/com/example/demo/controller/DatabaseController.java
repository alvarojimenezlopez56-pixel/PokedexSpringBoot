package com.example.demo.controller;

import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.jdbc.core.JdbcTemplate;
import org.springframework.web.bind.annotation.*;

import java.util.List;
import java.util.Map;

@RestController
public class DatabaseController {

    @Autowired
    private JdbcTemplate jdbcTemplate;

    @GetMapping("/h2-console")
    public String showConsole() {
        return "<html><body style='font-family: Arial; padding: 20px; background-color: #f4f4f9;'>" +
               "<h2>💻 Consola SQL de Pokedex</h2>" +
               "<p>Escribe tu consulta SQL abajo (ej: <b>SELECT * FROM POKEMON;</b>)</p>" +
               "<form action='/execute-sql' method='post'>" +
               "<textarea name='query' rows='4' cols='50' style='padding: 10px; font-family: monospace; font-size: 16px;'>SELECT * FROM POKEMON;</textarea><br><br>" +
               "<button type='submit' style='padding: 10px 20px; background-color: #4CAF50; color: white; border: none; cursor: pointer;'>Ejecutar SELECT</button>" +
               "</form>" +
               "</body></html>";
    }

    @PostMapping("/execute-sql")
    public String executeSql(@RequestParam String query) {
        StringBuilder html = new StringBuilder("<html><body style='font-family: Arial; padding: 20px;'>");
        html.append("<h2>Resultado de: <i>").append(query).append("</i></h2>");
        html.append("<a href='/h2-console' style='color: blue; text-decoration: none;'>⬅ Volver a la consola</a><br><br>");

        try {
            List<Map<String, Object>> result = jdbcTemplate.queryForList(query);
            if (result.isEmpty()) {
                html.append("<p>La tabla está vacía o la consulta no devolvió resultados.</p>");
            } else {
                html.append("<table border='1' cellpadding='10' style='border-collapse: collapse;'>");
                // Cabeceras
                html.append("<tr style='background-color: #ddd;'>");
                for (String columnName : result.get(0).keySet()) {
                    html.append("<th>").append(columnName).append("</th>");
                }
                html.append("</tr>");
                // Datos
                for (Map<String, Object> row : result) {
                    html.append("<tr>");
                    for (Object value : row.values()) {
                        html.append("<td>").append(value != null ? value.toString() : "NULL").append("</td>");
                    }
                    html.append("</tr>");
                }
                html.append("</table>");
            }
        } catch (Exception e) {
            html.append("<p style='color: red;'><b>Error ejecutando SQL:</b> ").append(e.getMessage()).append("</p>");
        }
        
        html.append("</body></html>");
        return html.toString();
    }
}
