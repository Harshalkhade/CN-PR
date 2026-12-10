# 11 TCP Calculator

## Aim

Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode. 
Calculator (Arithmetic) 
Calculator (Trigonometry)

## Run the Java programs

1. Compile with `javac TCPServer.java TCPClient.java`.

2. Start Wireshark on the loopback adapter, Ethernet, or Wi-Fi and apply `tcp.port == 5000`.

3. Run `java TCPServer` in one terminal, then `java TCPClient` in another. For two computers, pass the server IP to `java TCPClient`.

4. Choose 3 and calculate 20 * 5. Choose 4 and calculate sin(30) with the angle in degrees.

5. Choose 5 to exit. Inspect the handshake, application data, and connection teardown. Save the capture.
