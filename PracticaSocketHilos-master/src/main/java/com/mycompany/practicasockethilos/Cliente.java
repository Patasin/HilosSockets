
package com.mycompany.practicasockethilos;

import java.io.*;
import java.net.*;

public class Cliente {

    public static void main(String[] args) throws IOException {

        Socket sc = new Socket("127.0.0.1", 5004);

        DataInputStream in = new DataInputStream(sc.getInputStream());
        DataOutputStream out = new DataOutputStream(sc.getOutputStream());

        BufferedReader teclado = new BufferedReader(new InputStreamReader(System.in));
        System.out.println("Ingrese su nombre para la subasta: ");    
        String miNombre = teclado.readLine();
        out.writeUTF(miNombre);
        
        new Thread(() -> {
            try {
                while (true) {
                    System.out.println(in.readUTF());
                }
            } catch (IOException e) {
                System.out.println("Desconectado del servidor");
            }
        }).start();

        
        while (true) {
            String msg = teclado.readLine();
            out.writeUTF(msg);
        }
    }
}
