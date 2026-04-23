
package com.mycompany.practicasockethilos;

import java.io.IOException;
import java.net.*;
import java.util.*;

public class Servidor {

    static List<HiloCliente> clientes = new ArrayList<>();
    static int contadorClientes = 1;


    static double mejorOferta = 0;
    static String mejorPostor = "Nadie";
    static String objeto = "objeto";

    public static void main(String[] args) throws IOException {

        ServerSocket servidor = new ServerSocket(5004);
        System.out.println("Servidor iniciado");

        while (true) {
            Socket sc = servidor.accept();

            HiloCliente hilo = new HiloCliente(sc);
            clientes.add(hilo);
            hilo.start();

            System.out.println(hilo.nombre + " conectado");
        }
    }

    public static void broadcast(String msg) {
        for (HiloCliente c : clientes) {
            c.enviar(msg);
        }
    }
}
