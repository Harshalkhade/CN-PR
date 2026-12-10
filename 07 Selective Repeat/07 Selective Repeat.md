# 07 Selective Repeat

## Aim

Write a program to simulate Selective Repeat Modes of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode.

## Run the simulation

1. Compile with `javac SelectiveRepeat.java ServerTCP.java ClientTCP.java`.

2. Run `java SelectiveRepeat` and enter 8 frames, a window size of 4, and lost frame 2. Verify that only frame 2 is retransmitted. Frames are numbered from 0.

## Capture the TCP demonstration

The simulation prints frame events to the console. Assignment_4.pdf uses the accompanying TCP client and server to generate traffic for Wireshark.

1. Start a loopback capture and apply `tcp.port == 3333`.

2. Run `java ServerTCP` in one terminal and `java ClientTCP` in a second terminal. Across two computers, capture on Ethernet or Wi-Fi and pass the server IP to `java ClientTCP`.

3. Send a message, then type `stop` to close the connection. Inspect the handshake, exchanged payloads and teardown. Save the capture.
