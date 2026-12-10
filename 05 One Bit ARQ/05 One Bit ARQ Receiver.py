# Write a program to simulate One Bit ARQ of Sliding Window Protocol in peer to peer mode and demonstrate the packets captured traces using Wireshark Packet Analyzer Tool for peer to peer mode. 

import socket

s = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)
s.bind(("127.0.0.1", 5000))

expected = 0
drop = True

while True:
    data, addr = s.recvfrom(1024)
    seq = int(data.decode())

    if seq == expected:
        print("Received Frame", seq)
        expected = 1 - expected
    else:
        print("Duplicate Frame", seq)

    if drop:
        print("ACK lost")
        drop = False
        continue

    s.sendto(str(seq).encode(), addr)
    print("Sent ACK", seq)
