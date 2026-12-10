# 18 TCP Multithreaded Chat Wireshark procedure

1. Open **Wireshark**.

2. Choose **Ethernet** for wired peers, **Wi-Fi** for wireless peers, or **Adapter for loopback traffic capture** when both programs run on the same PC using `127.0.0.1`. Double-click the interface to start capturing.

3. Type `tcp.port == 5000` in the **display filter** bar and press Enter.

4. Open two terminals. Run `python "18 TCP Multithreaded Chat.py"` in each. Choose **1** in the first terminal and **2** in the second. On the connector, enter the listener’s IP or `127.0.0.1` on one PC.

5. Send a short message in each direction, then type `exit` in both terminals.

6. Click the red square to stop capturing.

7. Find the TCP three-way handshake. Expand **Transmission Control Protocol** on a data packet and note the ports, sequence and acknowledgment numbers, and flags. Use **Follow > TCP Stream** to view both messages.

8. Choose **File > Save As** and save the capture as `18_TCP_Chat.pcapng` in this practical folder.
