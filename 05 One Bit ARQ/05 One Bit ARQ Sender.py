# Write a program to simulate One Bit ARQ of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode. 

import socket

s = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
s.settimeout(2)

seq = 0

for i in range(4):
    while True:
        s.sendto(str(seq).encode(), ("127.0.0.1", 5000))
        print("Sent Frame", seq)

        try:
            ack, addr = s.recvfrom(1024)

            if int(ack.decode()) == seq:
                print("Received ACK", seq)
                seq = 1 - seq
                break

        except socket.timeout:
            print("Timeout! Resending frame")

s.close()
