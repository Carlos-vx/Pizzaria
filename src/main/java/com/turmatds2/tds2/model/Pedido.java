package com.turmatds2.tds2.model;

import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import lombok.Data;

@Data
@Entity
public class Pedido {
    
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long idPedido;
    private String dataHora;

    //Chave estrangeira
    @ManyToOne
    @JoinColumn(name = "idCliente")
    private Cliente cliente;
    //Chave estrangeira
    @ManyToOne
    @JoinColumn(name = "idEntregador")
    private Entregador entregador;
}
