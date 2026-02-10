package com.duoc.speedfast.tipospedidos;

import com.duoc.speedfast.EstadoPedido;

public abstract class Pedido {

    protected int idPedido;
    public String direccionEntrega;
    protected double distanciaKm;
    protected EstadoPedido estado;

    public Pedido(int idPedido, String direccionEntrega, double distanciaKm) {
        this.idPedido = idPedido;
        this.direccionEntrega = direccionEntrega;
        this.distanciaKm = distanciaKm;
        this.estado = EstadoPedido.PENDIENTE;
    }
//Mostrar resumen en pantalla
    @Override
    public String toString(){
        return getTipoPedido() + " #" + idPedido +
                " (" + estado + ")";
    }
    public void mostrarResumen() {
        System.out.println("[Resumen de pedido]");
        System.out.println("Tipo de pedido: " + getTipoPedido());
        System.out.println("Numero de Pedido: #00" + idPedido);
        System.out.println("Dirección: " + direccionEntrega);
        System.out.println("Distancia: " + distanciaKm + " Km");
        System.out.println("Estado: " + estado);
    }
    //Abstracto para calcular tiempo de entrega
    public abstract int calcularTiempoEntrega();

    public void asignarRepartidor() {
        System.out.println("Asignando repartidor ...");
    }

    // Sobrecarga
    public void asignarRepartidor(String nombreRepartidor) {
        System.out.println("Pedido asignado a " + nombreRepartidor );
    }
    public int getIdPedido() {
        return idPedido;
    }
//mostrar eltipo de pedido en pantalla cuando el repartidor lo recoge
    public String getTipoPedido(){
        return this.getClass().getSimpleName();
    }

    public String getDireccionEntrega() {
        return direccionEntrega;
    }
    public double getDistanciaKm(){
        return distanciaKm;
    }
    public EstadoPedido getEstado() {
        return estado;
    }
    public void setEstado(EstadoPedido estado) {
        this.estado = estado;
    }
}
