# 19 UDP Multithreaded Chat Wireshark procedure

1. Open **Wireshark**.

2. Choose **Ethernet** for wired peers, **Wi-Fi** for wireless peers, or **Adapter for loopback traffic capture** when both programs run on the same PC using `127.0.0.1`. Double-click the interface to start capturing.

3. Type `udp.port == 5000 || udp.port == 5001` in the **display filter** bar and press Enter.

4. Run `python "19 UDP Multithreaded Chat.py"` in two terminals. On peer A use local port 5000 and peer port 5001. On peer B reverse the ports. Enter the opposite peer’s IP, or use `127.0.0.1` for both on one PC.

5. Send a short message in each direction. Type `exit` in both terminals.

6. Click the red square to stop capturing.

7. Select one datagram in each direction and expand **User Datagram Protocol**. Check the reversed source and destination ports, length and checksum. Expand **Data** or use **Follow > UDP Stream** to view the messages.

8. Choose **File > Save As** and save the capture as `19_UDP_Chat.pcapng` in this practical folder.
