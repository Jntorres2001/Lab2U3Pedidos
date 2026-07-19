package com.espe.pedidos;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;

import java.util.Set;

@Entity
public class Pedido {

    private static final Set<String> ESTADOS_VALIDOS = Set.of("PENDIENTE", "PAGADO", "ENVIADO");

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private String cliente;
    private Double total;
    private String estado; // PENDIENTE, PAGADO, ENVIADO

    protected Pedido() {
        // Constructor vacio requerido por JPA
    }

    public Pedido(String cliente, Double total, String estado) {
        validarEstado(estado);
        this.cliente = cliente;
        this.total = total;
        this.estado = estado;
    }

    public Pedido(Long id, String cliente, Double total, String estado) {
        validarEstado(estado);
        this.id = id;
        this.cliente = cliente;
        this.total = total;
        this.estado = estado;
    }

    private void validarEstado(String estado) {
        if (estado == null || !ESTADOS_VALIDOS.contains(estado)) {
            throw new IllegalArgumentException("Estado invalido: " + estado);
        }
    }

    public Long getId() {
        return id;
    }

    public void setId(Long id) {
        this.id = id;
    }

    public String getCliente() {
        return cliente;
    }

    public void setCliente(String cliente) {
        this.cliente = cliente;
    }

    public Double getTotal() {
        return total;
    }

    public void setTotal(Double total) {
        this.total = total;
    }

    public String getEstado() {
        return estado;
    }

    public void setEstado(String estado) {
        validarEstado(estado);
        this.estado = estado;
    }
}
