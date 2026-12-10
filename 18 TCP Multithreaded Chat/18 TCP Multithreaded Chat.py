# Write a program using TCP Berkeley socket primitives for wired /wireless network for  Multithreaded chat. Demonstrate the packets captured traces using Wireshark/Fiddler for traffic analysis tool  in peer to peer mode. 

import socket
import threading

def receive():
    while True:
        try:
            msg = s.recv(1024).decode()
            if not msg:
                break
            print("\nFriend:", msg)
        except OSError:
            break

mode = input("Enter 1 to listen, 2 to connect: ")

s = socket.socket(socket.AF_INET, socket.SOCK_STREAM)

if mode == "1":
    s.bind(("0.0.0.0", 5000))
    s.listen(1)
    print("Waiting for connection...")
    s, addr = s.accept()
else:
    ip = input("Enter peer IP: ")
    s.connect((ip, 5000))

print("Connected! Start chatting.")

threading.Thread(target=receive, daemon=True).start()

while True:
    msg = input("You: ")
    if msg == "exit":
        break
    s.sendall(msg.encode())

s.close()
