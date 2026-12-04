/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 com.productos_mavenproject1_jar_1.0-SNAPSHOTPU*/
package com.bamboosmile.dao;

import com.productos.entities.*;
import jakarta.persistence.*;
import java.util.List;

public class BamboosmileDAO {
    private final EntityManagerFactory emf;
    private final EntityManager em;

    public BamboosmileDAO() {
        emf = Persistence.createEntityManagerFactory("BamboosmilePU");
        em = emf.createEntityManager();
    }

    public void inicializarProductos() {
        em.getTransaction().begin();
        try {
            Long count = em.createQuery("SELECT COUNT(p) FROM Producto p", Long.class).getSingleResult();
            if (count == 0) {
                
                // 1. Creamos TODAS las categorías
                Categoria catCepillos = new Categoria("Cepillos");
                Categoria catPastas = new Categoria("Pastas");
                Categoria catHigiene = new Categoria("Higiene Dental"); // Faltaba inicializar
                Categoria catAccesorios = new Categoria("Accesorios Eco"); // Faltaba inicializar
                Categoria catCuidadoPersonal = new Categoria("Cuidado Personal");
                Categoria catEnjuague = new Categoria("Enjuague Bucal");

                em.persist(catCepillos);
                em.persist(catPastas);
                em.persist(catHigiene);
                em.persist(catAccesorios);
                em.persist(catCuidadoPersonal);
                em.persist(catEnjuague);

                // 2. Creamos los Productos
                Producto p1 = new Producto("Refill de pasta 125 ml", 6.25, 100);
                p1.getCategorias().add(catPastas);
                
                Producto p2 = new Producto("Cepillo de bambu 10 000 cerdas", 6.25, 100);
                p2.getCategorias().add(catCepillos);
                
                Producto p3 = new Producto("Hilo Dental Carbón Activo", 4.50, 70);
                p3.getCategorias().add(catAccesorios);

                Producto p4 = new Producto("Refill Pasta Dental Sensitive", 6.00, 60);
                p4.getCategorias().add(catHigiene);
                
                Producto p5 = new Producto("Cepillo de Bambú Infantil", 3.00, 80);
                p5.getCategorias().add(catCepillos);

                // Cuidado Personal
                Producto p6 = new Producto("Desodorante Roll-On 50ml", 7.00, 40);
                p6.getCategorias().add(catCuidadoPersonal);

                Producto p7 = new Producto("Gel de Ducha 250ml", 6.00, 30);
                p7.getCategorias().add(catCuidadoPersonal);

                Producto p8 = new Producto("Limpiador de Lengua de Acero Inoxidable", 12.94, 20);
                p8.getCategorias().add(catCuidadoPersonal);

                Producto p9 = new Producto("Pasta Dental Natural Kids 60ml", 5.00, 45);
                p9.getCategorias().add(catHigiene); 

                // Enjuague Bucal
                Producto p10 = new Producto("Enjuague Bucal Natural 250 ml", 5.97, 30);
                p10.getCategorias().add(catEnjuague);

                Producto p11 = new Producto("Enjuague Bucal So Natural Protección Completa 250 ml", 6.50, 25);
                p11.getCategorias().add(catEnjuague);

                Producto p12 = new Producto("Spray Bucal Natural 60 ml", 4.50, 40);
                p12.getCategorias().add(catEnjuague);

                // 3. Guardamos todo en la base de datos
                em.persist(p1); em.persist(p2); em.persist(p3); em.persist(p4);
                em.persist(p5); em.persist(p6); em.persist(p7); em.persist(p8);
                em.persist(p9); em.persist(p10); em.persist(p11); em.persist(p12);

                System.out.println("✅ Catálogo inicial cargado con éxito.");
            } else {
                System.out.println("ℹ️ El catálogo ya tiene productos. No se insertaron datos duplicados.");
            }
            em.getTransaction().commit();
        } catch (Exception e) {
            em.getTransaction().rollback();
            e.printStackTrace();
        }
    }
    
    
    
   public static void main(String[] args) {
    BamboosmileDAO dao = new BamboosmileDAO();
    
    // 1. Forzamos la limpieza de la base de datos
     dao.limpiarBaseDeDatos(); 
    
    // 2. Ahora sí, como está vacía, insertará los 12 productos
    dao.inicializarProductos();
    
    // 3. Consultamos para verificar
    // ... resto de tu código
     
     dao.cerrar();
        System.out.println("Proceso terminado.");
   }
   
       // Método para procesar un pedido y descontar stock
    public boolean procesarPedido(List<DetalleFactura> detalles, String estado, Double total) {
        em.getTransaction().begin();
        try {
            // 1. Creamos la cabecera de la Factura (el pedido)
            Factura factura = new Factura();
            factura.setFecha(java.time.LocalDate.now()); // Fecha actual // Fecha actual
            factura.setEstado(estado);
            factura.setValorTotal(total);
            
            // NOTA: Para simplificar, asumiremos que no hay IVA ni descuento en este ejemplo
            // Si tu entidad Factura pide más campos obligatorios (como subtotal, iva), asígnalos aquí.
            
            em.persist(factura); // Guardamos la factura primero

            // 2. Recorremos los productos del pedido
            for (DetalleFactura detalle : detalles) {
                // Buscamos el producto real en la base de datos
                Producto prodDB = em.find(Producto.class, detalle.getProducto().getId());
                
                // Verificamos si hay stock suficiente
                if (prodDB.getCantidad() >= detalle.getCantidad()) {
                    // Descontamos el stock
                    prodDB.setCantidad(prodDB.getCantidad() - detalle.getCantidad());
                    em.merge(prodDB); // Actualizamos el producto en la BD
                    
                    // Guardamos el detalle del pedido
                    detalle.setFactura(factura); // Le asignamos la factura que creamos
                    em.persist(detalle);
                } else {
                    throw new Exception("Stock insuficiente para: " + prodDB.getNombre());
                }
            }
            
            em.getTransaction().commit();
            return true; // Todo salió bien
        } catch (Exception e) {
            em.getTransaction().rollback();
            System.err.println("Error al procesar pedido: " + e.getMessage());
            return false; // Hubo un error, no se guardó nada
        }
    }
   
   
   
    public List<Producto> buscarProductosPorNombre(String string) {
        String jpql = "SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(:texto)";
        TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);
        query.setParameter("texto", "%" + string + "%");
        return query.getResultList();
    }

    public void cerrar() {
        if (em != null) em.close();
        if (emf != null) emf.close();
    }

    private void limpiarBaseDeDatos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

      // Consulta JPQL con Filtrado, Ordenamiento y Paginación para Clientes
    public List<Cliente> obtenerClientesPaginados(String filtroNombre, int pagina, int tamanoPagina) {
        // 1. Filtrado (LIKE) y Ordenamiento (ORDER BY)
        String jpql = "SELECT c FROM Cliente c WHERE LOWER(c.nombre) LIKE LOWER(:filtro) ORDER BY c.nombre ASC";
        
        TypedQuery<Cliente> query = em.createQuery(jpql, Cliente.class);
        query.setParameter("filtro", "%" + filtroNombre + "%");
        
        // 2. Paginación
        query.setFirstResult((pagina - 1) * tamanoPagina);
        query.setMaxResults(tamanoPagina);
        
        return query.getResultList();
    }  

    
}