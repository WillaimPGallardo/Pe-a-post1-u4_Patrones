package com.universidad.pedidos.command;

import com.universidad.pedidos.modelo.Pedido;

public class ComandoAplicarDescuento implements Comando {

    private final Pedido pedido;
    private double totalAnterior;

    public ComandoAplicarDescuento(Pedido pedido, double porcentaje) {
        this.pedido = pedido;
    }

    public void execute() {
        totalAnterior = pedido.getTotal();
        pedido.setTotal(totalAnterior * 0.9);
        System.out.println("[CMD] Descuento aplicado");
    }

    public void undo() {
        pedido.setTotal(totalAnterior);
        System.out.println("[UNDO] Descuento revertido");
    }
}