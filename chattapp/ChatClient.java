package com.mycompany.chattapp;

import java.io.*;
import java.net.*;

public class ChatClient {
    public static void main(String[] args) throws Exception {
        Socket socket = new Socket("192.168.101.76", 12345);
        BufferedReader input = new BufferedReader(new InputStreamReader(System.in));
        PrintWriter out = new PrintWriter(socket.getOutputStream(), true);
        BufferedReader in = new BufferedReader(new InputStreamReader(socket.getInputStream()));

        System.out.print("Ingresa tu nombre: ");
        String name = input.readLine();
        out.println(name);

        // Hilo para escuchar mensajes
        new Thread(() -> {
            try {
                String msg;
                while ((msg = in.readLine()) != null) {
                    System.out.println(msg);
                }
            } catch (Exception e) {
                System.out.println("Desconectado del servidor");
            }
        }).start();

        // Hilo para enviar mensajes
        String text;
        while ((text = input.readLine()) != null) {
            out.println(text);
        }
    }
}