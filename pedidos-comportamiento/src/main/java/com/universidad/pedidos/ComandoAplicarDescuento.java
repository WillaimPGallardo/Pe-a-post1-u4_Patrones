package com.universidad.pedidos;

import com.universidad.pedidos.command.*;
import com.universidad.pedidos.cor.*;
import com.universidad.pedidos.modelo.Pedido;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.*;
import org.springframework.boot.autoconfigure.SpringBootApplication;

@SpringBootApplication
public class ComandoAplicarDescuento implements Comando {

    private final Pedido pedido;
    private final double porcentaje;
    private double totalAnterior;

    public ComandoAplicarDescuento(Pedido pedido, double porcentaje) {
        this.pedido = pedido;
        this.porcentaje = porcentaje;
    }

    public void execute() {
        totalAnterior = pedido.getTotal();
        pedido.setTotal(totalAnterior * (1 - porcentaje / 100));
        System.out.println("[CMD] Descuento aplicado");
    }

    public void undo() {
        pedido.setTotal(totalAnterior);
        System.out.println("[UNDO] Descuento revertido");
    }
}