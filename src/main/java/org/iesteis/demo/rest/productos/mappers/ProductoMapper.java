package org.iesteis.demo.rest.productos.mappers;

import org.iesteis.demo.rest.categorias.models.Categoria;
import org.iesteis.demo.rest.productos.dto.ProductoCreateRequest;
import org.iesteis.demo.rest.productos.dto.ProductoResponse;
import org.iesteis.demo.rest.productos.dto.ProductoUpdateRequest;
import org.iesteis.demo.rest.productos.models.Producto;
import org.springframework.stereotype.Component;

import java.time.LocalDateTime;

@Component
public class ProductoMapper {
    public Producto toProduct(ProductoCreateRequest request, Categoria categoria) {
        return Producto.builder()
                .marca(request.getMarca())
                .modelo(request.getModelo())
                .descripcion(request.getDescripcion())
                .precio(request.getPrecio())
                .imagen(request.getImagen())
                .stock(request.getStock())
                .categoria(categoria)
                .build();
    }

    public Producto toProduct(ProductoUpdateRequest request, Producto producto, Categoria categoria) {
        // Creamos el producto actualizado con los campos que nos llegan actualizando el updateAt y si son null no se actualizan y se quedan los anteriores
        return Producto.builder()
                .id(producto.getId())
                .marca(request.getMarca() != null ? request.getMarca() : producto.getMarca())
                .modelo(request.getModelo() != null ? request.getModelo() : producto.getModelo())
                .descripcion(request.getDescripcion() != null ? request.getDescripcion() : producto.getDescripcion())
                .precio(request.getPrecio() != null ? request.getPrecio() : producto.getPrecio())
                .imagen(request.getImagen() != null ? request.getImagen() : producto.getImagen())
                .stock(request.getStock() != null ? request.getStock() : producto.getStock())
                .uuid(producto.getUuid())
                .createdAt(producto.getCreatedAt())
                .updatedAt(LocalDateTime.now())
                .categoria(categoria)
                .build();
    }

    public ProductoResponse toProductResponseDto(Producto producto) {
        return ProductoResponse.builder()
                .id(producto.getId())
                .marca(producto.getMarca())
                .modelo(producto.getModelo())
                .descripcion(producto.getDescripcion())
                .precio(producto.getPrecio())
                .imagen(producto.getImagen())
                .categoria(producto.getCategoria().getNombre())
                .stock(producto.getStock())
                .createdAt(producto.getCreatedAt())
                .updatedAt(producto.getUpdatedAt())
                .uuid(producto.getUuid())
                .build();
    }
}
