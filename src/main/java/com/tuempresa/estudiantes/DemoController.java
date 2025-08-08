package com.tuempresa.estudiantes;

import org.springframework.web.bind.annotation.*;

import java.util.HashMap;
import java.util.Map;

@RestController
@RequestMapping("/api/demo")
public class DemoController {

    @GetMapping
    public Map<String, String> metodoGet() {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Se utilizó el método GET");
        return respuesta;
    }

    @PostMapping
    public Map<String, String> metodoPost() {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Se utilizó el método POST");
        return respuesta;
    }

    @PutMapping
    public Map<String, String> metodoPut() {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Se utilizó el método PUT");
        return respuesta;
    }

    @DeleteMapping
    public Map<String, String> metodoDelete() {
        Map<String, String> respuesta = new HashMap<>();
        respuesta.put("mensaje", "Se utilizó el método DELETE");
        return respuesta;
    }
}
