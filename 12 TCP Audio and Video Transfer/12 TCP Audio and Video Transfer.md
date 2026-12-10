# 12 TCP Audio and Video Transfer

## Aim

Write a program using TCP Berkeley socket primitives for wired /wireless network for following. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode.
Audio file transfer
Video file transfer

## Procedure

1. Connect two lab peers over TCP. Have the receiver listen on port 5000.

2. Send an audio file and a video file as separate binary transfers. Send each file length first, then stream the bytes. Save each received file under a local filename.

3. Compare the original and received file sizes and SHA-256 hashes. Open each received file to verify playback.

4. Capture in Wireshark with `tcp.port == 5000`, then inspect the handshake and data packets and save the capture.
