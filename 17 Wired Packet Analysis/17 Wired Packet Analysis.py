# Write a program to analyze following packet formats captured through Wireshark for wired Network. 1. Ethernet 2. IP 3.TCP 4. UDP

from scapy.all import *

packets = rdpcap("capture.pcapng")

for layer in [Ether, IP, TCP, UDP]:
    print("\nProtocol:", layer.__name__)
    for p in packets:
        if layer in p:
            print(p[layer].fields)
            break
    else:
        print("No matching packet found")
