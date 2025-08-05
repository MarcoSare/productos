package org.marco.productos.entities;

import jakarta.persistence.*;

@Entity
@Table(name = "PRODUCTOS")
public class Producto {

    @Id
    @GeneratedValue(strategy = GenerationType.SEQUENCE, generator = "PRODUCTOS_SEQ")
    @SequenceGenerator(name = "PRODUCTOS_SEQ", sequenceName = "PRODUCTOS_SEQ", allocationSize = 1)
    @Column(name = "ID_PRODUCTO")
    private Long id;
    @Column(name = "NOMBRE", nullable = false, length = 30)
    private String nombre;
    @Column(name = "DESCRIPCION", nullable = false, length = 50)
    private String descripcion;
    @Column(name = "PRECIO", nullable = false)
    private Double precio;
    @Column(name = "STOCK", nullable = false)
    private Integer stcok;

    public void setId(Long id) {
        this.id = id;
    }

    public String getNombre() {
        return nombre;
    }

    public void setNombre(String nombre) {
        this.nombre = nombre;
    }

    public String getDescripcion() {
        return descripcion;
    }

    public void setDescripcion(String descripcion) {
        this.descripcion = descripcion;
    }

    public Double getPrecio() {
        return precio;
    }

    public void setPrecio(Double precio) {
        this.precio = precio;
    }

    public Integer getStcok() {
        return stcok;
    }

    public void setStcok(Integer stcok) {
        this.stcok = stcok;
    }

    public Long getId() {
        return id;
    }
}
