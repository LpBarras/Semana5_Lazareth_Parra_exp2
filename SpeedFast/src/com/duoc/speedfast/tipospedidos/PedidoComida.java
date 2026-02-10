package com.duoc.speedfast.tipospedidos;

public class PedidoComida extends Pedido {

    public PedidoComida(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }

    @Override
    public int calcularTiempoEntrega(){
        return 15 + (int)(2*distanciaKm);
    }
    @Override
    public void asignarRepartidor() {
        System.out.println("Pedido de COMIDA");
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Asignando repartidor...\nValidando mochila termica...\nPedido asignado a " + nombreRepartidor);
    }
}
