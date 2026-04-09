package com.example.socket;

import org.junit.jupiter.api.Test;
import static org.junit.jupiter.api.Assertions.*;

public class ServerTest {

    @Test
    void testServerMessage() {

        Server server = new Server();

        String result = server.startServer();

        assertEquals("Hello from Server", result);

    }
}