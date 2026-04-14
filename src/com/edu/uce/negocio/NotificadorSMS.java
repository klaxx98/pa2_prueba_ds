package com.edu.uce.negocio;

public class NotificadorSMS implements Notificador {

    @Override
    public void enviar(String telefono, String mensaje) {
        System.out.println("Se envia el SMS al telefono: " + telefono);
        System.out.println("Con el mensaje: " + mensaje);
    }

}
