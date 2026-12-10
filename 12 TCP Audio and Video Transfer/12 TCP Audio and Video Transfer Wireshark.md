# 12 TCP Audio and Video Transfer Wireshark procedure

1. Open **Wireshark**.

2. Choose **Ethernet** for wired peers, **Wi-Fi** for wireless peers, or **Adapter for loopback traffic capture** when both programs run on the same PC using `127.0.0.1`. Double-click the interface to start capturing.

3. Use the TCP audio/video transfer program when available. This folder currently contains the assignment procedure. Start the receiver first, then connect the sender to the receiver IP.

4. Type `tcp.port == 5000` in the **display filter** bar and press Enter. Substitute your program’s port if it uses another one.

5. Send one audio file and one video file. Confirm the receiver saves both, then compare file sizes or SHA-256 hashes.

6. Click the red square to stop capturing.

7. Find the handshake, then inspect data packets by expanding **Transmission Control Protocol**. Compare source and destination ports, sequence and acknowledgment numbers, and payload lengths. Use **Follow > TCP Stream** on each transfer’s connection, or use packet timestamps to distinguish the two transfers if they share a connection.

8. Choose **File > Save As** and save the capture as `12_TCP_Audio_Video.pcapng` in this practical folder.
