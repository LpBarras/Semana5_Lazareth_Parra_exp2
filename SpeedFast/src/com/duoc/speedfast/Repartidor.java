package com.duoc.speedfast;

import com.duoc.speedfast.tipospedidos.Pedido;
import java.util.Random;

//se utiliza random para simular tiempos entre 2 y 5 segundos entre partes de la entrega, para simular las demoras en la vida real
public class Repartidor implements Runnable {

    private String nombre;
    private ZonaDeCarga zona;

    public Repartidor(String nombre, ZonaDeCarga zona){
        this.nombre = nombre;
        this.zona = zona;

    }
    @Override
    public void run(){
        Random random = new Random();
        try  {
            while (true) {
                Pedido pedido = zona.retirarPedido();
                if (pedido == null) {
                    break;//cuando no quedan pedidos
                }
                pedido.setEstado(EstadoPedido.EN_REPARTO);
                System.out.println("Repartidor: " + nombre + " retiró pedido #" +pedido);
                Thread.sleep(1000 + random.nextInt(2000));//tiempo de espera

                pedido.setEstado(EstadoPedido.ENTREGADO);
                System.out.println(nombre + " entregó el pedido #" + pedido);
            }
        } catch (InterruptedException e){
            System.out.println("Entrega interrumpida");
        }
    }
}
