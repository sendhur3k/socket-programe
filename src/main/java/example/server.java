package com.example.socket;

import java.io.*;
import java.net.*;

public class Server {

    public String startServer() {
        String msg = "Hello from Server";
        return msg;
    }

    public static void main(String[] args) {

        try {

            ServerSocket server = new ServerSocket(5000);
            System.out.println("Server Started");

            Socket socket = server.accept();

            DataOutputStream out =
                    new DataOutputStream(socket.getOutputStream());

            out.writeUTF("Hello Client");

            server.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}