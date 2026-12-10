# 13 UDP File Transfer Wireshark procedure

1. Open **Wireshark**.

2. Choose **Ethernet** for wired peers, **Wi-Fi** for wireless peers, or **Adapter for loopback traffic capture** when both programs run on the same PC using `127.0.0.1`. Double-click the interface to start capturing.

3. Type `udp.port == 5000` in the **display filter** bar and press Enter.

4. Compile with `javac UDPFilePeer.java`. Run `java UDPFilePeer` on both peers and select **2. Receive File** on the receiver.

5. On the sender choose **1. Send File**, enter the receiver IP, and enter the path to a small test file. Use `127.0.0.1` for two terminals on the same PC. Repeat for a script, text, audio and video file, selecting **Receive File** again before each transfer.

6. Compare each file under `received` with the original using SHA-256.

7. Click the red square to stop capturing.

8. Expand **User Datagram Protocol** and compare source port, destination port and length. In each transfer, look for the filename, data chunks up to 1,024 bytes and the final datagram with an empty payload. Its UDP length is 8 bytes for the header.

9. Choose **File > Save As** and save the capture as `13_UDP_File_Transfer.pcapng` in this practical folder.
