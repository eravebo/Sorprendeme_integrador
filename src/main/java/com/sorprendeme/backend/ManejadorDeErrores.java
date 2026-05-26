package com.sorprendeme.backend;

import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.ExceptionHandler;
import org.springframework.web.bind.annotation.RestControllerAdvice;

import java.time.LocalDateTime;
import java.util.HashMap;
import java.util.Map;

@RestControllerAdvice
public class ManejadorDeErrores {

    @ExceptionHandler(RuntimeException.class)
    public ResponseEntity<Map<String, Object>> manejarRuntimeException(RuntimeException ex) {
        try {
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("error", ex.getMessage());
            respuesta.put("mensaje", "No se pudo completar la operación. Verifica los datos enviados e intenta de nuevo.");
            respuesta.put("sugerencia", "Si el problema persiste, contacta al administrador del sistema.");
            respuesta.put("timestamp", LocalDateTime.now().toString());
            respuesta.put("estado", 400);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @ExceptionHandler(IllegalArgumentException.class)
    public ResponseEntity<Map<String, Object>> manejarArgumentoInvalido(IllegalArgumentException ex) {
        try {
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("error", ex.getMessage());
            respuesta.put("mensaje", "Los datos enviados no son válidos. Revisa los campos del formulario.");
            respuesta.put("sugerencia", "Asegúrate de que todos los campos obligatorios estén completos y con el formato correcto.");
            respuesta.put("timestamp", LocalDateTime.now().toString());
            respuesta.put("estado", 400);
            return ResponseEntity.status(HttpStatus.BAD_REQUEST).body(respuesta);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }

    @ExceptionHandler(Exception.class)
    public ResponseEntity<Map<String, Object>> manejarExcepcionGeneral(Exception ex) {
        try {
            Map<String, Object> respuesta = new HashMap<>();
            respuesta.put("error", "Ocurrió un error inesperado en el servidor.");
            respuesta.put("detalle", ex.getMessage());
            respuesta.put("mensaje", "El servidor tuvo un problema procesando tu solicitud.");
            respuesta.put("sugerencia", "Intenta de nuevo en unos minutos. Si el error continúa, comunícate con soporte.");
            respuesta.put("timestamp", LocalDateTime.now().toString());
            respuesta.put("estado", 500);
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).body(respuesta);
        } catch (Exception e) {
            return ResponseEntity.status(HttpStatus.INTERNAL_SERVER_ERROR).build();
        }
    }
}