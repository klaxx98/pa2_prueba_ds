package com.edu.uce.negocio;

public class PedidoService {

    public void registrar(Pedido pedido) {

        System.out.println("Registrando pedido...");
        System.out.println("Cliente: " + pedido.getCleinte());
        System.out.println("Total: " + pedido.getTotal());
        System.out.println("¡Guardando en la base de datos!");

        if (pedido.getTotal() > 100) {
            // Enviar un email al cliente
            NotificadorEmail m = new NotificadorEmail();
            m.enviar(pedido.getCorreo(), " Se ha creado un pedido para ser atendido");
        } else {
            // Enviar un SMS al cliente
            NotificadorSMS s = new NotificadorSMS();
            s.enviar(pedido.getTelefono(), " Su pedido ha sido registrado");
        }

    }

}
