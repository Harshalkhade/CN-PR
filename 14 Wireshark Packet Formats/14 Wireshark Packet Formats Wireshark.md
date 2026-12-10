# 14 Wireshark Packet Formats Wireshark procedure

1. Open **Wireshark**.

2. Select **Wi-Fi** or **Ethernet** and double-click to start. Repeat the capture on the other interface if both are available.

3. Generate IPv4 traffic in Command Prompt. Use `ping -4 <peer-ip>` with an actual lab peer address, `curl.exe -4 --http1.1 http://example.com` for TCP, and `nslookup example.com` for DNS over UDP. If a packet type is absent, check the interface and repeat its command while capture is running.

4. Click the red square to stop capturing.

5. Apply one filter at a time. Use `eth` for source and destination MAC and EtherType, `ip` for IPv4 addresses, TTL and protocol, `tcp` for ports, sequence numbers and flags, and `udp` for ports, length and checksum. Expand the matching protocol in the packet details pane.

6. On Wi-Fi, look for Ethernet II when the adapter presents Ethernet-formatted frames. If the capture exposes native 802.11 frames, apply `wlan` and inspect the Wi-Fi address fields.

7. Save the captures in this folder as `14_WiFi.pcapng` and `14_Ethernet.pcapng`, using the name that matches each interface.
