# 10 TCP Hello and File Transfer Wireshark procedure

1. Open **Wireshark**.

2. Choose **Ethernet** for wired peers, **Wi-Fi** for wireless peers, or **Adapter for loopback traffic capture** when both programs run on the same PC using `127.0.0.1`. Double-click the interface to start capturing.

3. Type `tcp.port == 5000` in the **display filter** bar and press Enter.

4. Compile with `javac TCPServer.java TCPClient.java`. Start `java TCPServer`, then start `java TCPClient` on the same PC. For two PCs, pass the server IP as the client argument.

5. Choose **1** and send a greeting. Choose **2** and send a small text file with recognizable contents. Verify the received copy and choose **5** to exit.

6. Click the red square to stop capturing.

7. Find SYN, SYN-ACK and ACK at the start of the connection.

8. Right-click a data packet and select **Follow > TCP Stream**. Find the greeting, file name, file contents and server response. The Java length fields may display as nonprintable bytes.

9. Choose **File > Save As** and save the capture as `10_TCP_Hello_File.pcapng` in this practical folder.
