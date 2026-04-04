package com.universidad.pedidos.cor;

import com.universidad.pedidos.modelo.Pedido;

public class ValidadorStock extends ValidadorPedido {

    @Override
    public boolean validar(Pedido pedido) {
        if (pedido.getCantidad() > 10) {
            System.out.println("[STOCK] RECHAZADO");
            return false;
        }
        System.out.println("[STOCK] OK");
        return delegar(pedido);
    }
}