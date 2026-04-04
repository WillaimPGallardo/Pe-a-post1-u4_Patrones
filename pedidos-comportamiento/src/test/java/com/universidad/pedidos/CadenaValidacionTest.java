package com.universidad.pedidos;

import com.universidad.pedidos.command.*;
import com.universidad.pedidos.cor.*;
import com.universidad.pedidos.modelo.Pedido;
import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

class CadenaValidacionTest {
@Test
    void testPedidoValido() {
        ValidadorPedido cadena = new ValidadorStock();
        cadena.setNext(new ValidadorMonto()).setNext(new ValidadorCredito());

        Pedido p = new Pedido("1", "A", 2, 20000, true);

        assertTrue(cadena.validar(p));
    }

    @Test
    void testUndo() {
        Pedido p = new Pedido("1", "A", 1, 10000, true);
        HistorialComandos h = new HistorialComandos();

        h.ejecutar(new ComandoConfirmar(p));
        h.deshacer();

        assertEquals("PENDIENTE", p.getEstado());
    }

    
}