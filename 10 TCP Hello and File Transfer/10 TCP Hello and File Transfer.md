# 10 TCP Hello and File Transfer

## Aim

Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode. 
Say Hello to Each other  
File transfer  \

## Run the Java programs

1. Compile with `javac TCPServer.java TCPClient.java`.

2. Start Wireshark on the loopback adapter, Ethernet, or Wi-Fi and apply `tcp.port == 5000`.

3. Run `java TCPServer` in one terminal, then `java TCPClient` in another. For two computers, pass the server IP to `java TCPClient`.

4. Choose 1 to exchange a greeting and 2 to send a test file. Compare the original and received files.

5. Choose 5 to exit. Inspect the handshake, application data, and connection teardown. Save the capture.
