package app;

import domain.Cliente;
import domain.Producto;
import service.PanaderiaService;

public class Main {
    public static void main(String[] args) {
        var service = new PanaderiaService();
        var cliente = new Cliente("Karen", "3001234567");
        var pedido = service.crearPedido(cliente);

        service.agregarItem(pedido, Producto.CROISSANT, 6);
        service.agregarItem(pedido, Producto.PAN_CHOCOLATE, 2);

        System.out.println(service.resumen(pedido));

        // CONFIRMAR
        service.confirmar(pedido);
        System.out.println("Pedido confirmado: " + pedido.getEstado());
    }
}
