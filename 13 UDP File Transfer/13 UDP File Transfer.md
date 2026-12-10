# 13 UDP File Transfer

## Aim

Write a program using UDP Berkeley Sockets for wired/wireless network to enable file transfer (Script, Text, Audio and Video one file each) between two machines. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool in peer to peer mode.

## Run the Java program

1. Compile with `javac UDPFilePeer.java`. Start `java UDPFilePeer` on both computers or in two terminals.

2. Capture on Ethernet, Wi-Fi or the loopback adapter and apply `udp.port == 5000`.

3. Choose **Receive File** first. On the sender, choose **Send File**, enter the receiver IP (use `127.0.0.1` on one computer), and enter the file path.

4. Repeat with one script, text, audio and video file. Outputs are written to `received`. Compare each received file's SHA-256 hash with the original.

5. Inspect the filename datagram, data chunks and final empty datagram. Save the capture.

This demo uses UDP without acknowledgments, retransmission, or reordering. Use a local lab connection and verify hashes after transfer.
