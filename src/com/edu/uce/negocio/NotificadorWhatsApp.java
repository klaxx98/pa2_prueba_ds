package com.edu.uce.negocio;

public class NotificadorWhatsApp implements Notificador {

    @Override
    public void enviar(String destino, String mensaje) {
        System.out.println("Enviando WhatsApp al número: " + destino);
        System.out.println("Con el mensaje: " + mensaje);
    }
}
