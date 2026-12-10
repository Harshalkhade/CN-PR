# 07 Selective Repeat Wireshark procedure

1. Open **Wireshark**.

2. Choose **Ethernet** for wired peers, **Wi-Fi** for wireless peers, or **Adapter for loopback traffic capture** when both programs run on the same PC using `127.0.0.1`. Double-click the interface to start capturing.

3. Type `tcp.port == 3333` in the **display filter** bar and press Enter.

4. Compile with `javac SelectiveRepeat.java ServerTCP.java ClientTCP.java`. Run `java SelectiveRepeat` with 8 frames, window size 4 and lost frame 2. The console should show only frame 2 retransmitted.

5. Run `java ServerTCP` on the listening peer. Run `java ClientTCP` on the same PC or pass the listening peer’s IP as its argument from a second PC.

6. Type a test message and verify the server’s reply. Type `stop` to end the session.

7. Click the red square to stop capturing.

8. Identify SYN, SYN-ACK and ACK, then right-click a data packet and choose **Follow > TCP Stream** to view the message and reply. Check the FIN or ACK packets at the end. The capture comes from the TCP demonstration. The sliding-window retransmissions are shown in the simulation console.

9. Choose **File > Save As** and save the capture as `07_SelectiveRepeat.pcapng` in this practical folder.
