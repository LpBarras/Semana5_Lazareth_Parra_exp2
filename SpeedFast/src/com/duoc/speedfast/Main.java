package com.duoc.speedfast;

import com.duoc.speedfast.tipospedidos.Pedido;
import com.duoc.speedfast.tipospedidos.PedidoComida;
import com.duoc.speedfast.tipospedidos.PedidoEncomienda;
import com.duoc.speedfast.tipospedidos.PedidoExpress;
import com.duoc.speedfast.interfaces.*;

import java.util.*;
import java.util.concurrent.ExecutorService;
import java.util.concurrent.Executors;

public class Main {
    private static int contadorId = 1; //Generador automatico de id para pedidos en menu

    public static void main(String[] args) {
        Scanner scanner = new Scanner(System.in);
        boolean salir = false; //menu se mantiene hasta seleccionar salir

        while (!salir) {
            System.out.println("\n #Sistema de ventas SPEEDFAST#");
            System.out.println("1. Ejecutar simulación de pedidos simple");
            System.out.println("2. Ejecutar menu");
            System.out.println("3. Ejecutar simulacion de repartidores sincronizados");
            System.out.println("4. Salir");
            System.out.print("Seleccione una opción: ");
            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion){
                case 1 -> simulacionAutomatica();
                case 2 -> modoMenu(scanner);
                case 3 -> {
                    simularRepartidoresSincronizados();
                    break;
                }
                case 4 -> {
                    salir = true;
                    System.out.println("Cerrando sistema SpeedFast...");
                }
                default -> System.out.println("Opción inválida.");
            }
        }
        scanner.close();
        }

        //Simulacion automatica de prueba
    private static void simulacionAutomatica() {
        System.out.println("#Simulacion automatica de prueba#");
        //creacion de pedidos
        Pedido[] pedidos = {
                new PedidoComida(1, "Av. Italia 123", 4),
                new PedidoEncomienda(2, "Los Alerces 456", 10),
                new PedidoExpress(3, "Providencia 789", 7)
        };
        //Repartidores designados
        String[] repartidores = { "Carlos", "María", "José" };

        System.out.println("=== Resumen y tiempos de entrega ===\n");

        for (int i = 0; i < pedidos.length; i++) {
            //Asignar el repartidor desde la lista
            pedidos[i].asignarRepartidor();                 // sobrescrita
            pedidos[i].asignarRepartidor(repartidores[i]); // sobrecargada
            System.out.println();
            //Mostrar los datos y calcular tiempo de entrega para cada pedido
            pedidos[i].mostrarResumen();
            System.out.println("Tiempo estimado de entrega: " + pedidos[i].calcularTiempoEntrega() + " minutos");
            // Iniciar despacho
            ControladorDeEnvios controlador =
                    new ControladorDeEnvios(pedidos[i]);
            controlador.despachar();

            System.out.println("---------------------\n");
        }
        //Cancelar un pedido
        ControladorDeEnvios controladorCancelacion =
                new ControladorDeEnvios(pedidos[1]); //segundo pedido
        controladorCancelacion.cancelar();
        //Ver historial de pedidos de la simulacion
        ControladorDeEnvios visor =
                new ControladorDeEnvios(pedidos[0]);
        visor.verHistorial();
    }

    //Simulador para repartidores concurrentes, se asignan direcciones fijas ara la simulacion

    public static void simularRepartidoresSincronizados(){
        System.out.println("\n Simulacion con sincronizacion de repartidores: ");
        ZonaDeCarga zona = new ZonaDeCarga();

        //Pedidos fijos
        zona.agregarPedido(new PedidoComida(1,"Av. Italia 456", 10));
        zona.agregarPedido(new PedidoExpress(2, "Providencia 123", 8));
        zona.agregarPedido(new PedidoComida(3, "Las condes 098", 11));
        zona.agregarPedido(new PedidoEncomienda(4,"El bosque 7658", 5));
        zona.agregarPedido(new PedidoExpress(5,"Maipú 654", 4));
        zona.agregarPedido(new PedidoEncomienda(6,"Santiago Centro 987", 7));


        java.util.concurrent.ExecutorService executor =
        //ejecutar hilos en paralelo
                java.util.concurrent.Executors.newFixedThreadPool(3);
        executor.execute(new Repartidor("Camila", zona));
        executor.execute(new Repartidor("José", zona));
        executor.execute(new Repartidor("Ana", zona));

        executor.shutdown();
        //Al terminar todas las entregas
        while (!executor.isTerminated()){

        }
        System.out.println("Todos los repartidores han completado sus entregas.\n");

    }

    //Modo menu
    private static void modoMenu(Scanner scanner) {
        Random random = new Random();
        ArrayList<Pedido> pedidos = new ArrayList<>();
        //Repartidores disponibles, se selecciona uno de forma aleatoria
        String[] repartidores =
                { "Carlos", "María", "José", "Ana", "Pedro" };

        boolean volver = false; //vuelve a menu principal para salir
        while (!volver) {

            System.out.println("\n--- Menú ---");
            System.out.println("1. Crear pedido");
            System.out.println("2. Despachar pedido");
            System.out.println("3. Cancelar pedido");
            System.out.println("4. Ver historial");
            System.out.println("5. Volver al menú principal");
            System.out.print("Seleccione una opción: ");

            int opcion = scanner.nextInt();
            scanner.nextLine();

            switch (opcion) {

                case 1 -> {
                    System.out.println("\nTipo de pedido:");
                    System.out.println("1. Comida");
                    System.out.println("2. Encomienda");
                    System.out.println("3. Express");
                    System.out.print("Seleccione tipo: ");

                    int tipo = scanner.nextInt();
                    scanner.nextLine();

                    System.out.print("Ingrese dirección: ");
                    String direccion = scanner.nextLine();

                    System.out.print("Ingrese distancia ( en km): ");
                    double distancia = scanner.nextDouble();

                    Pedido pedido = null;

                    if (tipo == 1)
                        pedido = new PedidoComida(contadorId++, direccion, distancia);
                    else if (tipo == 2)
                        pedido = new PedidoEncomienda(contadorId++, direccion, distancia);
                    else if (tipo == 3)
                        pedido = new PedidoExpress(contadorId++, direccion, distancia);
                    else {
                        System.out.println("Tipo inválido."); //restriccion
                        break;
                    }

                    pedidos.add(pedido);

                    String repartidor =
                            repartidores[random.nextInt(repartidores.length)]; //selecciona repartidor

                    pedido.asignarRepartidor();
                    pedido.asignarRepartidor(repartidor);

                    pedido.mostrarResumen();
                    System.out.println("Tiempo estimado: "
                            + pedido.calcularTiempoEntrega() + " minutos");
                }

                case 2 -> {
                    Pedido p = seleccionarPedido(scanner, pedidos);
                    if (p != null) {
                        new ControladorDeEnvios(p).despachar();
                        pedidos.remove(p);
                    } else {
                        System.out.println("No se puede despachar pedidos, no hay ninguno activo.");
                    }
                }

                case 3 -> {
                    Pedido p = seleccionarPedido(scanner, pedidos);
                    if (p != null) {
                        new ControladorDeEnvios(p).cancelar();
                        pedidos.remove(p);
                    } else {
                        System.out.println("No se puede cancelar pedidos, no hay ninguno activo.");
                    }
                }

                case 4 -> {
                    new ControladorDeEnvios(null).verHistorial();
                }

                case 5 -> volver = true;

                default -> System.out.println("Opción inválida.");
            }
        }
    }
//utilidad para encontrar y selccionar pedidos
private static Pedido seleccionarPedido(
        Scanner scanner, ArrayList<Pedido> pedidos) {

    if (pedidos.isEmpty()) {
        System.out.println("No hay pedidos activos.");
        return null;
    }

    System.out.println("\nPedidos activos:");
    for (Pedido p : pedidos) {
        System.out.println("ID: " + p.getIdPedido()
                + " | Dirección: " + p.direccionEntrega);
    }

    System.out.print("Ingrese ID: ");
    int id = scanner.nextInt();

    for (Pedido p : pedidos) {
        if (p.getIdPedido() == id)
            return p;
    }

    System.out.println("Pedido no encontrado.");
    return null;
    }
}