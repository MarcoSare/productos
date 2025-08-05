package org.marco.productos.mappers;


import org.marco.productos.dto.ProductoRequest;
import org.marco.productos.dto.ProductoResponse;
import org.marco.productos.entities.Producto;
import org.springframework.stereotype.Component;

@Component
public class ProductoMapper {

    public Producto requestToEntity(ProductoRequest req) {
        if (req == null) {
            return null;
        }
        Producto producto = new Producto();
        producto.setNombre(req.nombre());
        producto.setDescripcion(req.descripcion());
        producto.setPrecio(req.precio());
        producto.setStcok(req.stock());
        return producto;
    }


    public ProductoResponse entityToResponse(Producto entity) {
        if (entity == null) {
            return null;
        }
        ProductoResponse response = new ProductoResponse(entity.getId(), entity.getNombre(), entity.getDescripcion(), entity.getPrecio(), entity.getStcok());
        return response;
    }
}
