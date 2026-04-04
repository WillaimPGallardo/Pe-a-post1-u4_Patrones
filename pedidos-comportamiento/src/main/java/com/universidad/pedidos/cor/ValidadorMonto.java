package com.universidad.pedidos.cor;

import com.universidad.pedidos.modelo.Pedido;

public class ValidadorMonto extends ValidadorPedido {

    @Override
    public boolean validar(Pedido pedido) {
        if (pedido.getTotal() < 5000) {
            System.out.println("[MONTO] RECHAZADO");
            return false;
        }
        System.out.println("[MONTO] OK");
        return delegar(pedido);
    }
}