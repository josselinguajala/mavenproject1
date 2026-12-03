/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Class.java to edit this template
 com.productos_mavenproject1_jar_1.0-SNAPSHOTPU*/
package com.bamboosmile.dao;

import com.productos.entities.*;
import jakarta.persistence.*;
import java.util.List;
import jakarta.persistence.EntityManager;
import jakarta.persistence.EntityManagerFactory;
import jakarta.persistence.Persistence;


    void inicializarProductos() {
        throw new UnsupportedOperationException("Not supported yet."); // Generated from nbfs://nbhost/SystemFileSystem/Templates/Classes/Code/GeneratedMethodBody
    }

public class BamboosmileDAO {
    private final EntityManagerFactory emf;
    private final EntityManager em;
        private Categoria catAccesorios;
        private Categoria catHigiene;

    public BamboosmileDAO() {
        emf = Persistence.createEntityManagerFactory("BamboosmilePU");
        em = emf.createEntityManager();
    }

    public void inicializarProductos() {
        em.getTransaction().begin();
         try {
        Long count = em.createQuery("SELECT COUNT(p) FROM Producto p", Long.class).getSingleResult();
        if (count == 0) {
            
            
            // ... dentro del if (count == 0) de tu método inicializarProductos()

// --- 4. Categoría de Cuidado Personal ---
Categoria catCuidadoPersonal = new Categoria("Cuidado Personal");
em.persist(catCuidadoPersonal);

// --- 5. Productos de Cuidado Personal ---
Producto p6 = new Producto("Desodorante Roll-On 50ml", 7.00, 40);
p6.getCategorias().add(catCuidadoPersonal);

Producto p7 = new Producto("Gel de Ducha 250ml", 6.00, 30);
p7.getCategorias().add(catCuidadoPersonal);

Producto p8 = new Producto("Limpiador de Lengua de Acero Inoxidable", 12.94, 20);
p8.getCategorias().add(catCuidadoPersonal);

// --- 6. Productos de Higiene Bucal (que también son de cuidado personal) ---
// Puedes reutilizar la categoría 'catHigiene' que ya tenías
Producto p9 = new Producto("Pasta Dental Natural Kids 60ml", 5.00, 45);
p9.getCategorias().add(catHigiene); // O podrías crear una subcategoría "Infantil"

Producto p10 = new Producto("Enjuague Bucal Natural 250ml", 5.97, 35);
p10.getCategorias().add(catHigiene);

Producto p11 = new Producto("Spray Bucal Natural 60ml", 4.50, 25); // Precio estimado
p11.getCategorias().add(catHigiene);

// --- Guardar todos los productos nuevos ---
em.persist(p6);
em.persist(p7);
em.persist(p8);
em.persist(p9);
em.persist(p10);
em.persist(p11);

// ... resto de tu código (commit, etc.)
            
            Categoria catCepillos = new Categoria("Cepillos");
            Categoria catPastas = new Categoria("Pastas");
            em.persist(catCepillos);
            em.persist(catPastas);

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
            
            em.persist(p1);
            em.persist(p2);
            em.persist(p3);
            em.persist(p4);
            em.persist(p5);
            // ... (agrega los demás productos)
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
    }

    // --- CONSULTA 1: Filtro y Ordenamiento ---
    public List<Producto> obtenerProductosPorCategoriaOrdenados(String nombreCategoria) {
        String jpql = "SELECT p FROM Producto p JOIN p.categorias c " +
                      "WHERE c.nombre = :catNombre ORDER BY p.precio DESC";
        TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);
        query.setParameter("catNombre", nombreCategoria);
        return query.getResultList();
    }

    // --- CONSULTA 2: Paginación ---
    public List<Factura> obtenerFacturasPaginadas(int pagina, int tamanoPagina) {
        String jpql = "SELECT f FROM Factura f ORDER BY f.fecha DESC";
        TypedQuery<Factura> query = em.createQuery(jpql, Factura.class);
        query.setFirstResult((pagina - 1) * tamanoPagina);
        query.setMaxResults(tamanoPagina);
        return query.getResultList();
    }

    // --- CONSULTA 3: Filtros y Join ---
    public List<Cliente> obtenerClientesVIP(Double montoMinimo) {
        String jpql = "SELECT DISTINCT c FROM Cliente c JOIN c.facturas f " +
                      "WHERE f.valorTotal >= :monto ORDER BY c.nombre ASC";
        TypedQuery<Cliente> query = em.createQuery(jpql, Cliente.class);
        query.setParameter("monto", montoMinimo);
        return query.getResultList();
    }

    public void cerrar() {
        if (em != null) em.close();
        if (emf != null) emf.close();
    }

    public List<Producto> buscarProductosPorNombre(String string) {
        String jpql = "SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(:texto)";
        
        TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);
        query.setParameter("texto", "%" + string + "%");
        
        return query.getResultList();
    }

/**
 *
 * @author Josselin
 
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

    // --- CREATE: Registrar un nuevo pedido (Factura) con sus detalles ---
    public void crearPedido(Factura factura, List<DetalleFacturaa> detalles) {
        em.getTransaction().begin();
        factura.setDetalles(detalles);
        for (DetalleFacturaa d : detalles) {
            d.setFactura(factura);
        }
        em.persist(factura); // Persiste en cascada los detalles
        em.getTransaction().commit();
    }

    // --- READ: Consultar pedidos de un cliente usando JPQL ---
    public List<Factura> obtenerPedidosPorCliente(Long clienteId) {
        String jpql = "SELECT f FROM Factura f WHERE f.cliente.id = :clienteId";
        TypedQuery<Factura> query = em.createQuery(jpql, Factura.class);
        query.setParameter("clienteId", clienteId);
        return query.getResultList();
    }

    // --- READ: Buscar productos por nombre con JPQL (LIKE) ---
    public List<Producto> buscarProductosPorNombre(String nombre) {
        String jpql = "SELECT p FROM Producto p WHERE LOWER(p.nombre) LIKE LOWER(:nombre)";
        TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);
        query.setParameter("nombre", "%" + nombre + "%");
        return query.getResultList();
    }
    
        // --- CONSULTA 1: FILTRO y ORDENAMIENTO ---
    // Obtener los productos de una categoría específica, ordenados por precio de mayor a menor.
    public List<Producto> obtenerProductosPorCategoriaOrdenados(String nombreCategoria) {
        String jpql = "SELECT p FROM Producto p JOIN p.categorias c " +
                      "WHERE c.nombre = :catNombre " +
                      "ORDER BY p.precio DESC";
        TypedQuery<Producto> query = em.createQuery(jpql, Producto.class);
        query.setParameter("catNombre", nombreCategoria);
        return query.getResultList();
    }

    // --- CONSULTA 2: PAGINACIÓN ---
    // Obtener los pedidos (facturas) de forma paginada (ej. para un frontend) ordenados por fecha reciente.
    public List<Factura> obtenerFacturasPaginadas(int pagina, int tamanoPagina) {
        String jpql = "SELECT f FROM Factura f ORDER BY f.fecha DESC";
        TypedQuery<Factura> query = em.createQuery(jpql, Factura.class);
        
        // Paginación: setFirstResult define desde qué registro empezar, setMaxResults cuántos traer
        query.setFirstResult((pagina - 1) * tamanoPagina); 
        query.setMaxResults(tamanoPagina);
        
        return query.getResultList();
    }

    // --- CONSULTA 3: FILTROS COMBINADOS (Rango) ---
    // Buscar clientes que tengan pedidos con un total mayor a un monto específico, ordenados por nombre.
    public List<Client> obtenerClientesVIP(Double montoMinimo) {
        String jpql = "SELECT DISTINCT c FROM Cliente c JOIN c.facturas f " +
                      "WHERE f.valorTotal >= :monto " +
                      "ORDER BY c.nombre ASC";
        TypedQuery<Client> query = em.createQuery(jpql, Client.class);
        query.setParameter("monto", montoMinimo);
        return query.getResultList();
    }

    // --- UPDATE: Actualizar el estado de un pedido (simulado con descuento) ---
    public void actualizarDescuentoPedido(Long facturaId, Double nuevoDescuento) {
        em.getTransaction().begin();
        Factura factura = em.find(Factura.class, facturaId);
        if (factura != null) {
            factura.setDescuento(nuevoDescuento);
            // Recalcular valorTotal
            factura.setValorTotal(factura.getSubtotal15() + factura.getIva() - nuevoDescuento);
            em.merge(factura);
        }
        em.getTransaction().commit();
    }

    // --- DELETE: Cancelar un pedido (eliminar Factura y sus detalles en cascada) ---
    public void cancelarPedido(Long facturaId) {
        em.getTransaction().begin();
        Factura factura = em.find(Factura.class, facturaId);
        if (factura != null) {
            em.remove(factura); // Elimina en cascada los DetalleFactura
        }
        em.getTransaction().commit();
    }

    // Cerrar recursos
    public void cerrar() {
        if (em != null) em.close();
        if (emf != null) emf.close();
    }
    
        // --- CREATE: Inicializar catálogo de productos ---
    public void inicializarProducto() {
        em.getTransaction().begin();
        
        // Verificamos si la tabla ya tiene datos para no duplicar
        Long count = em.createQuery("SELECT COUNT(p) FROM Producto p", Long.class).getSingleResult();
        
        if (count == 0) {
            // Creamos los productos (asignando un stock por defecto, ej. 100 unidades)
            Producto p1 = new Producto("Refill de pasta 125 ml", 6.25, 100);
            Producto p2 = new Producto("Cepillo de bambu 10 000 cerdas", 6.25, 100);
            Producto p3 = new Producto("Cepillo dental de bambu kids", 6.25, 100);
            Producto p4 = new Producto("Cepillo dental de bambu normal", 6.25, 100);
            Producto p5 = new Producto("Pasta dental natural fresh", 8.52, 100);
            Producto p6 = new Producto("Pasta dental natural kids", 8.52, 100);

            em.persist(p1);
            em.persist(p2);
            em.persist(p3);
            em.persist(p4);
            em.persist(p5);
            em.persist(p6);
            
            System.out.println("Catálogo de productos inicializado correctamente.");
        } else {
            System.out.println("El catálogo ya contiene productos. No se insertaron duplicados.");
        }
        
        em.getTransaction().commit();
    }
    
}
*/