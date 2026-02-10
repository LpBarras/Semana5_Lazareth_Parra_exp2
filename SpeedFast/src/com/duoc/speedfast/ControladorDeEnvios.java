package com.duoc.speedfast;

import com.duoc.speedfast.interfaces.Cancelable;
import com.duoc.speedfast.interfaces.Despachable;
import com.duoc.speedfast.interfaces.Rastreable;
import com.duoc.speedfast.tipospedidos.*;

import java.util.ArrayList;

public class ControladorDeEnvios
    implements Despachable, Cancelable, Rastreable {
        private Pedido pedido;
        private static ArrayList<String> historial = new ArrayList<>();

        public ControladorDeEnvios(Pedido pedido){
            this.pedido = pedido;
        }

        @Override
                public void despachar(){
            String registro = "Pedido #" + pedido.getIdPedido() + " despachado.";
            System.out.println(registro);
            historial.add(registro);

        }
        @Override
                public void cancelar() {
            String registro = "Pedido #" + pedido.getIdPedido() + " cancelado.";
            System.out.println(registro);
            historial.add(registro);
        }
        @Override
        public void verHistorial() {
            System.out.println("\n [Historial de entregas]");
            for (String h : historial) {
                System.out.println("- " + h);
            }
    }
}
