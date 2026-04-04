package com.universidad.pedidos.command;

import com.universidad.pedidos.modelo.Pedido;

public class ComandoConfirmar implements Comando {

    private final Pedido pedido;
    private String estadoAnterior;

    public ComandoConfirmar(Pedido pedido) {
        this.pedido = pedido;
    }

    public void execute() {
        estadoAnterior = pedido.getEstado();
        pedido.setEstado("CONFIRMADO");
        System.out.println("[CMD] Confirmado");
    }

    public void undo() {
        pedido.setEstado(estadoAnterior);
        System.out.println("[UNDO] Revertido");
    }
}