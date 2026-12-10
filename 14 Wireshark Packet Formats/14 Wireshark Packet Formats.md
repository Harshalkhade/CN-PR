# 14 Wireshark Packet Formats

## Aim

Analyze packet formats of Ethernet, IP, TCP and UDP captured using Wireshark/Fiddler for traffic analysis tool in peer to peer mode for wired and wireless networks. 

## Procedure

Practical 14 – Analyze Ethernet, IPv4, TCP and UDP using Wireshark

Procedure to Perform Practical

#### 1. Prepare the network

Connect the laptop to a Wi-Fi network or mobile hotspot.

Open Command Prompt (CMD).

Run the following command to check the IP address:

```text
ipconfig
```

#### 2. Start capturing

Open Wireshark.

Select the Wi-Fi network interface.

Double-click on the Wi-Fi interface to start capturing packets.

#### 3. Generate traffic

Open Command Prompt without stopping Wireshark.

Generate ICMP traffic using:

```text
ping 8.8.8.8
```

Generate TCP traffic using:

```text
curl -4 --http1.1 http://example.com
```

Generate UDP traffic using:

```text
nslookup example.com 8.8.8.8
```

#### 4. Stop the capture

Return to Wireshark.

Click the red square button to stop capturing packets.

#### 5. Inspect Ethernet

Analyze Ethernet packets:

Apply the display filter `eth`.

Select an IPv4 packet.

Expand Ethernet II.

Observe Source MAC, Destination MAC and EtherType.

#### 6. Inspect IPv4

Analyze IPv4 packets:

Apply the display filter `ip`.

Select any packet.

Expand Internet Protocol Version 4.

Observe Source IP, Destination IP, TTL, Protocol and Header Length.

#### 7. Inspect TCP

Analyze TCP packets:

Apply the display filter `tcp.port == 80`.

Observe SYN, SYN-ACK and ACK packets.

Select a TCP packet.

Expand Transmission Control Protocol.

Observe Source Port, Destination Port, Sequence Number, Acknowledgment Number and Flags.

#### 8. Inspect UDP

Analyze UDP packets:

Apply the display filter `udp.port == 53`.

Select a DNS packet.

Expand User Datagram Protocol.

Observe Source Port, Destination Port, Length and Checksum.

#### 9. Save the capture

Go to File → Save As.

Save the captured packets as Practical_14.pcapng.

#### Commands to Remember

```text
ipconfig
ping 8.8.8.8
curl -4 --http1.1 http://example.com
nslookup example.com 8.8.8.8
```

#### Filters to Remember

- Ethernet: eth
- IPv4: ip
- TCP: tcp
- UDP: udp
- ICMP: icmp
