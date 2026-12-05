package com.dongaston.service;

import org.json.JSONObject;

import java.io.BufferedReader;
import java.io.InputStreamReader;
import java.net.HttpURLConnection;
import java.net.URL;
import java.nio.charset.StandardCharsets;

public class ApiConsultaService {

    public String consultarCliente(String documento) throws Exception {
        if (documento == null || documento.trim().isEmpty()) {
            throw new IllegalArgumentException("Ingrese un número de documento.");
        }

        String endpoint = "https://jsonplaceholder.typicode.com/users/1";
        URL url = new URL(endpoint);
        HttpURLConnection conn = (HttpURLConnection) url.openConnection();
        conn.setRequestMethod("GET");
        conn.setConnectTimeout(4000);
        conn.setReadTimeout(4000);

        int status = conn.getResponseCode();
        if (status != HttpURLConnection.HTTP_OK) {
            throw new RuntimeException("Error HTTP al consultar API: " + status);
        }

        StringBuilder sb = new StringBuilder();
        try (BufferedReader br = new BufferedReader(
                new InputStreamReader(conn.getInputStream(), StandardCharsets.UTF_8))) {
            String linea;
            while ((linea = br.readLine()) != null) {
                sb.append(linea);
            }
        } finally {
            conn.disconnect();
        }

        JSONObject json = new JSONObject(sb.toString());
        if (!json.has("name") || json.isNull("name")) {
            throw new RuntimeException("Dato no encontrado en la respuesta JSON.");
        }
        return json.getString("name");
    }
}