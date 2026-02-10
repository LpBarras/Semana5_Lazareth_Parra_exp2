package com.duoc.speedfast.tipospedidos;

public class PedidoEncomienda extends Pedido {

    public PedidoEncomienda(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega,distanciaKm);
    }
    @Override
    public int calcularTiempoEntrega(){
        return 20 + (int)(1.5*distanciaKm);
    }
    @Override
    public void asignarRepartidor() {
        System.out.println("Pedido de ENCOMIENDA");
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Asignando repartidor...\nValidando peso y embalaje...\nPedido asignado a " + nombreRepartidor);
    }
}
