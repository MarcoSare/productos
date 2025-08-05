package org.marco.productos.services;

import org.marco.productos.dto.ProductoRequest;
import org.marco.productos.dto.ProductoResponse;
import org.marco.productos.entities.Producto;
import org.marco.productos.mappers.ProductoMapper;
import org.marco.productos.repositories.ProductoRepository;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
public class ProductoServiceImpl implements ProductoService {

    private final ProductoRepository repository;
    private final ProductoMapper mapper;
    public ProductoServiceImpl(ProductoRepository repository, ProductoMapper mapper) {
        this.repository = repository;
        this.mapper = mapper;
    }


    @Override
    @Transactional(readOnly = true)
    public List<ProductoResponse> listar() {
        return repository.findAll().stream().map(mapper::entityToResponse).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public ProductoResponse obtenerPorId(Long id) {
        return mapper.entityToResponse(repository.findById(id).orElseThrow());
    }

    @Override
    @Transactional()
    public ProductoResponse insertar(ProductoRequest request) {
       return mapper.entityToResponse(repository.save(mapper.requestToEntity(request)));
    }

    @Override
    @Transactional()
    public ProductoResponse actualizar(ProductoRequest request, Long id) {
        Producto producto = repository.findById(id).orElseThrow();
        producto.setNombre(request.nombre());
        producto.setDescripcion(request.descripcion());
        producto.setPrecio(request.precio());
        producto.setStcok(request.stock());
        return mapper.entityToResponse(repository.save(producto));
    }

    @Override
    @Transactional()
    public ProductoResponse eliminar(Long id) {
        Producto producto = repository.findById(id).orElseThrow();
        repository.deleteById(id);
        return mapper.entityToResponse(producto);
    }
}
