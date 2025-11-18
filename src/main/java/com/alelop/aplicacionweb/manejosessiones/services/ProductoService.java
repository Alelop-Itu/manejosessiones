package com.alelop.aplicacionweb.manejosessiones.services;

import com.alelop.aplicacionweb.manejosessiones.models.Producto;
import jakarta.servlet.http.HttpServletRequest;

import java.util.List;
import java.util.Optional;

public interface ProductoService {
    // Declara el métodos 'listar' que debe ser implementado
    // Este métodos no recibe argumentos y retorna una lista de objetos Producto
    List<Producto> listar();
}

