# Write a program using UDP Berkeley socket primitives for wired /wireless network for  Multithreaded chat. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode.

import socket
import threading

s = socket.socket(socket.AF_INET, socket.SOCK_DGRAM)

port = int(input("Enter your port: "))
s.bind(("0.0.0.0", port))

ip = input("Enter peer IP: ")
peer_port = int(input("Enter peer port: "))

def receive():
    while True:
        msg, addr = s.recvfrom(1024)
        print("\nFriend:", msg.decode())

threading.Thread(target=receive, daemon=True).start()

print("Start chatting!")

while True:
    msg = input("You: ")
    if msg == "exit":
        break
    s.sendto(msg.encode(), (ip, peer_port))

s.close()
