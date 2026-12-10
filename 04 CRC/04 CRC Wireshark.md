# 04 CRC Wireshark procedure

1. Open **Wireshark**.

2. Choose **Ethernet** for wired peers, **Wi-Fi** for wireless peers, or **Adapter for loopback traffic capture** when both programs run on the same PC using `127.0.0.1`. Double-click the interface to start capturing.

3. Type `tcp.port == 5000` in the **display filter** bar and press Enter.

4. Run the CRC program. Enter `1011` and copy the displayed codeword. Enter a same-length copy with one bit flipped. Record the resulting NACK and retransmitted codeword. This console program produces no network traffic.

5. Use the TCP chat program from Practical 18 to carry the example between lab peers. Run `python "18 TCP Multithreaded Chat.py"` on both peers. Choose **1** on the listener and **2** on the connector, then enter the listener IP. Enter `127.0.0.1` when using two terminals on one PC.

6. Send the CRC codeword through the chat. Send a second message containing a version with a flipped bit. This manually demonstrates the two payloads. The console program performs the error check separately.

7. Click the red square to stop capturing.

8. Right-click a matching packet and choose **Follow > TCP Stream**. Compare the two bit strings with the console output. Expand **Transmission Control Protocol** to see the source and destination ports.

9. Choose **File > Save As** and save the capture as `04_CRC.pcapng` in this practical folder.
