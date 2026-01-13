package app;

import model.*;

public class Main {

    public static void main(String[] args) {

        Pedido pedidoComida = new PedidoComida(1, "Av. Colores 742");
        Pedido pedidoEncomienda = new PedidoEncomienda(2, "Los Carrera 983");
        Pedido pedidoExpress = new PedidoExpress(3, "Av. América 411");

        Pedido[] pedidos = {pedidoComida, pedidoEncomienda, pedidoExpress};

        // Asignacion versión generica
        for (Pedido pedido : pedidos) {
            pedido.asignarRepartidor();
            System.out.println();
        }

        System.out.println();

        // Asignacion version con nombre de repartidor
        pedidos[0].asignarRepartidor("Federico Pérez");
        System.out.println();
        pedidos[1].asignarRepartidor("Sofia Gómez");
        System.out.println();
        pedidos[2].asignarRepartidor("Carlos Sanchez");

    }
}
