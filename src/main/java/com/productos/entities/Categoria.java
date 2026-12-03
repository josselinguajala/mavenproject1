/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.productos.entities;

import com.productos.entities.Producto;
import jakarta.persistence.*;
import java.util.List;
import java.util.ArrayList;


@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false, unique = true)
    private String nombre;

    // Relación N:M (Categoria es el lado inverso)
    @ManyToMany(mappedBy = "categorias")
    private List<Producto> productos = new ArrayList<>();

    public Categoria() {}

    public Categoria(String nombre) {
        this.nombre = nombre;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public String getNombre() { return nombre; }
    public void setNombre(String nombre) { this.nombre = nombre; }
    public List<Producto> getProductos() { return productos; }
    public void setProductos(List<Producto> productos) { this.productos = productos; }
}
/**
 *
 * @author Josselin
 */
/**
 * Entidad que representa una categoría de productos (ej. Cepillos, Pastas).
 * Relación ManyToMany bidireccional con Producto.
 
@Entity
@Table(name = "categorias")
public class Categoria {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String nombre;

    // Relación N:M (ManyToMany). El lado dueño es Producto, aquí solo mapeamos.
    @ManyToMany(mappedBy = "categorias")
    private List<Producto> productos;

    // Getters y Setters...
}
*/