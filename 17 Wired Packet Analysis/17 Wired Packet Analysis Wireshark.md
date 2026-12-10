# 17 Wired Packet Analysis Wireshark procedure

1. Open **Wireshark**.

2. Connect by Ethernet and double-click the **Ethernet** interface to start capturing.

3. Generate IPv4 traffic in Command Prompt. Use `ping -4 <peer-ip>` with an actual lab peer address, `curl.exe -4 --http1.1 http://example.com` for TCP, and `nslookup example.com` for DNS over UDP. If a packet type is absent, check the interface and repeat its command while capture is running.

4. Click the red square to stop capturing.

5. Apply one filter at a time. Use `eth` for source and destination MAC and EtherType, `ip` for IPv4 addresses, TTL and protocol, `tcp` for ports, sequence numbers and flags, and `udp` for ports, length and checksum. Expand the matching protocol in the packet details pane.

6. Choose **File > Save As** and save the capture as `capture.pcapng` in this practical folder.

7. In a terminal opened in this practical folder, run `python -m pip install scapy` if needed. Run `python "17 Wired Packet Analysis.py"`. Compare its first matching Ethernet, IPv4, TCP and UDP headers with those shown in Wireshark.
