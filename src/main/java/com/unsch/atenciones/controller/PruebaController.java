package com.unsch.atenciones.controller;

import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RestController;

import java.util.Map;

@RestController
public class PruebaController {

    @GetMapping("/api/prueba")
    public Map<String, String> prueba() {
        return Map.of(
                "mensaje", "Sistema de Atenciones Médicas funcionando",
                "estado", "OK"
        );
    }
}