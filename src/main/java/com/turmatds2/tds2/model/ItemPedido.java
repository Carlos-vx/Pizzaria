package com.turmatds2.tds2.model;



import jakarta.persistence.Entity;
import jakarta.persistence.GeneratedValue;
import jakarta.persistence.GenerationType;
import jakarta.persistence.Id;
import jakarta.persistence.JoinColumn;
import jakarta.persistence.ManyToOne;
import jakarta.persistence.OneToOne;
import lombok.Data;

@Data
@Entity
public class ItemPedido {
    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long codIntemPedido;

    //Chave estrangeira
    @OneToOne
    @JoinColumn(name = "codPizza")
    private Pizza pizza;

    //Chave estramgeira
    @ManyToOne
    @JoinColumn(name = "idPedido")
    private Pedido pedido;

}
