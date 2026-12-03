/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 */
package com.productos.entities;

/**
 *
 * @author Josselin
 */
import jakarta.persistence.*;
import jakarta.persistence.Entity;
import jakarta.persistence.Column;

/**import javax.persistence.Entity;**/
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.Table;
import lombok.Getter;
import lombok.NoArgsConstructor;
import lombok.Setter;

@Entity
@Table(name = "detalle_factura")
public class DetalleFactura {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer cantidad;

    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

        // Agrega este campo dentro de tu clase Factura
    @Column(name = "estado", length = 20)
    private String estado; // Ejemplo: "PENDIENTE", "PAGADO", "ENVIADO"

    // Agrega su Getter y Setter
    public String getEstado() { return estado; }
    public void setEstado(String estado) { this.estado = estado; }
    
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factura_id", nullable = false)
    private Factura factura;

    public DetalleFactura() {}

    public DetalleFactura(Integer cantidad, Producto producto, Factura factura) {
        this.cantidad = cantidad;
        this.producto = producto;
        this.factura = factura;
    }

    public Long getId() { return id; }
    public void setId(Long id) { this.id = id; }
    public Integer getCantidad() { return cantidad; }
    public void setCantidad(Integer cantidad) { this.cantidad = cantidad; }
    public Producto getProducto() { return producto; }
    public void setProducto(Producto producto) { this.producto = producto; }
    public Factura getFactura() { return factura; }
    public void setFactura(Factura factura) { this.factura = factura; }
}

/**
 * Entidad que representa la línea de detalle de un pedido (factura).
 * Relación ManyToOne con Producto: muchos detalles pueden referenciar un mismo producto.
 * Relación ManyToOne con Factura: muchos detalles pertenecen a una misma factura.
 * Esta entidad es el "lado dueño" (owning side) de ambas relaciones.

@Entity
@Table(name = "detalle_facturaa")
   public class DetalleFacturaa{

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    @Column(nullable = false)
    private Integer cantidad;

    // ManyToOne con Producto. @JoinColumn define la FK en esta tabla.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "producto_id", nullable = false)
    private Producto producto;

    // ManyToOne con Factura. @JoinColumn define la FK en esta tabla.
    @ManyToOne(fetch = FetchType.LAZY)
    @JoinColumn(name = "factura_id", nullable = false)
    private Factura factura;

    // Constructores, getters y setters
    public DetalleFacturaa() {}

    public DetalleFacturaa(Integer cantidad, Producto producto, Factura factura) {
        this.cantidad = cantidad;
        this.producto = producto;
        this.factura = factura;
    }

    // Getters y setters omitidos

    public void setFactura(Factura factura) {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }
} */