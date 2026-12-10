# 14 Wireshark Packet Formats

## Aim

Analyze packet formats of Ethernet, IP, TCP and UDP captured using Wireshark/Fiddler for traffic analysis tool in peer to peer mode for wired and wireless networks. 

## Procedure

```text
Practical 14 – Analyze Ethernet, IPv4, TCP and UDP using Wireshark
Procedure to Perform Practical
Connect the laptop to a Wi-Fi network or mobile hotspot.
Open Command Prompt (CMD).
Run the following command to check the IP address:
ipconfig
Open Wireshark.
Select the Wi-Fi network interface.
Double-click on the Wi-Fi interface to start capturing packets.
Open Command Prompt without stopping Wireshark.
Generate ICMP traffic using:
ping 8.8.8.8
Generate TCP traffic using:
curl -4 --http1.1 http://example.com
Generate UDP traffic using:
nslookup example.com 8.8.8.8
Return to Wireshark.
Click the red square button to stop capturing packets.
Analyze Ethernet packets:
Apply filter: eth
Select an IPv4 packet.
Expand Ethernet II.
Observe Source MAC, Destination MAC and EtherType.
Analyze IPv4 packets:
Apply filter: ip
Select any packet.
Expand Internet Protocol Version 4.
Observe Source IP, Destination IP, TTL, Protocol and Header Length.
Analyze TCP packets:
Apply filter: tcp.port == 80
Observe SYN, SYN-ACK and ACK packets.
Select a TCP packet.
Expand Transmission Control Protocol.
Observe Source Port, Destination Port, Sequence Number, Acknowledgment Number and Flags.
Analyze UDP packets:
Apply filter: udp.port == 53
Select a DNS packet.
Expand User Datagram Protocol.
Observe Source Port, Destination Port, Length and Checksum.
Go to File → Save As.
Save the captured packets as Practical_14.pcapng.
Commands to Remember
ipconfig
ping 8.8.8.8
curl -4 --http1.1 http://example.com
nslookup example.com 8.8.8.8
Filters to Remember
Ethernet: eth
IPv4: ip
TCP: tcp
UDP: udp
ICMP: icmp
```
