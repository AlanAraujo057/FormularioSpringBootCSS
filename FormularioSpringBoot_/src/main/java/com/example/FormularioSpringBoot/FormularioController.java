package com.example.FormularioSpringBoot;

import org.springframework.http.MediaType;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RestController;
import java.util.Map;

@RestController
public class FormularioController {

    @PostMapping(
            path = "/formulario",
            consumes = MediaType.APPLICATION_JSON_VALUE,
            produces = MediaType.APPLICATION_JSON_VALUE)
    public Map<String,String> saludar(@RequestBody Map<String, String> datos){

        String nombre  = datos.get("nombre");
        String apellidopaterno = datos.get("apellidopaterno");
        String apellidomaterno = datos.get("apellidomaterno");
        String email = datos.get("email");

        if (nombre == null || nombre.isBlank() ||
                apellidopaterno == null || apellidopaterno.isBlank() ||
                apellidomaterno == null || apellidomaterno.isBlank() ||
                email == null || email.isBlank()) {

            return Map.of("mensaje", "Todos los campos son obligatorios.");
        }
        String mensaje = "Hola " + nombre + " " + apellidopaterno + ", tus datos han sido enviados";
        return Map.of("mensaje", mensaje);
    }

}