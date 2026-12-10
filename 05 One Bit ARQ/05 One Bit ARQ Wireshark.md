# 05 One Bit ARQ Wireshark procedure

1. Open **Wireshark**.

2. Double-click **Adapter for loopback traffic capture** to start capturing. These scripts use `127.0.0.1`, so run both on the same PC.

3. Type `udp.port == 5000` in the **display filter** bar and press Enter.

4. Run `python "05 One Bit ARQ Receiver.py"` in one terminal. Run `python "05 One Bit ARQ Sender.py"` in another.

5. Wait for the sender to finish, then stop the receiver with Ctrl+C.

6. Click the red square to stop capturing.

7. Find the first two sender packets with sequence value `0`. The first has no ACK and the second appears about two seconds later. The ACK travels in the reverse direction. Expand **User Datagram Protocol** to compare ports and **Data** to inspect the payload. Observe subsequent sequence values alternating between `0` and `1`.

8. Choose **File > Save As** and save the capture as `05_OneBitARQ.pcapng` in this practical folder.
