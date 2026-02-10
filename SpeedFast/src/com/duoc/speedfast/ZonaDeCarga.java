package com.duoc.speedfast;

import com.duoc.speedfast.tipospedidos.Pedido;
import java.util.LinkedList;
import java.util.Queue;

public class ZonaDeCarga {
    private Queue<Pedido> colaPedidos = new LinkedList<>();

    public synchronized void agregarPedido (Pedido p) {
        colaPedidos.add(p);
        System.out.println("Se agrego pedido #" + p);
    }
    public synchronized Pedido retirarPedido() {
        if (colaPedidos.isEmpty()) {
            return null;
        }
        return colaPedidos.poll();
    }
}
