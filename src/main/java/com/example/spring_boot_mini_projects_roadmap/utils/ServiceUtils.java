package com.example.spring_boot_mini_projects_roadmap.utils;

import com.example.spring_boot_mini_projects_roadmap.DTOs.ProductRequestDTO;
import com.example.spring_boot_mini_projects_roadmap.models.Product;
import org.springframework.http.HttpStatus;
import org.springframework.web.server.ResponseStatusException;

import java.util.UUID;

// Clase de utilidad que agrupa métodos de ayuda que se usan en la capa de servicio.
public class ServiceUtils {

    public ServiceUtils() {
    }

    /**
     * Convierte un String (ID de URL) a un objeto UUID.
     * Lanza un 400 Bad Request si el formato es incorrecto.
     */
    public static UUID CastToUUID(String id) {
        UUID idCasted;
        try {
            idCasted = UUID.fromString(id);
        } catch (IllegalArgumentException e) {
            throw new ResponseStatusException(HttpStatus.BAD_REQUEST, "El formato del Id introducido no es el esperado");
        }
        return idCasted;
    }
}
