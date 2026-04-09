package com.example.socket;

import java.io.*;
import java.net.*;

public class Client {

    public static void main(String[] args) {

        try {

            Socket socket = new Socket("localhost",5000);

            DataInputStream in =
                    new DataInputStream(socket.getInputStream());

            String msg = in.readUTF();

            System.out.println("Server says: " + msg);

            socket.close();

        } catch(Exception e) {
            System.out.println(e);
        }
    }
}