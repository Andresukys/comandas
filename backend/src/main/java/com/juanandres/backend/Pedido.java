package com.juanandres.backend;

import jakarta.persistence.ElementCollection;
import jakarta.persistence.Entity;
import jakarta.persistence.FetchType;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.OrderColumn;
import java.util.List;

// Cada objeto Pedido es una fila de la tabla "pedido"
@Entity
public class Pedido {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Integer id;

    private int mesa;

    // Los platos se guardan en una tabla aparte, unida al pedido
    @ElementCollection(fetch = FetchType.EAGER)
    @OrderColumn
    private List<String> platos;

    private String estado;

    protected Pedido() {}

    public Pedido(int mesa, List<String> platos, String estado) {
        this.mesa = mesa;
        this.platos = platos;
        this.estado = estado;
    }

    public Integer getId() { return id; }

    public int getMesa() { return mesa; }

    public List<String> getPlatos() { return platos; }

    public String getEstado() { return estado; }

    public void setEstado(String estado) { this.estado = estado; }
}
