package com.duoc.speedfast.tipospedidos;

public class PedidoExpress extends Pedido {

    public PedidoExpress(int idPedido, String direccionEntrega, double distanciaKm) {
        super(idPedido, direccionEntrega, distanciaKm);
    }
    @Override
    public int calcularTiempoEntrega(){
        int tiempo = 10;
        if (distanciaKm > 5){
            tiempo += 5;
        }
        return tiempo;
    }
    @Override
    public void asignarRepartidor() {
        System.out.println("Pedido EXPRESS");
    }

    @Override
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Asignando repartidor...\nReparidor más cercano con disponibilidad inmediata encontrado...\nPedido asignado a " + nombreRepartidor);
    }
}
