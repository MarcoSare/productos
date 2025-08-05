package org.marco.productos.services;

import org.marco.productos.dto.ProductoRequest;
import org.marco.productos.dto.ProductoResponse;

import java.util.List;

public interface ProductoService  {
        List<ProductoResponse> listar();
        ProductoResponse obtenerPorId(Long id);
        ProductoResponse insertar(ProductoRequest request);
        ProductoResponse actualizar(ProductoRequest request, Long id);
        ProductoResponse eliminar(Long id);

}

