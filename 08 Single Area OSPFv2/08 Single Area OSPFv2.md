# 08 Single Area OSPFv2

## Aim

Dynamic Routing Deployment via Single-Area OSPFv2.

## Procedure

```text
Practical 8 – Dynamic Routing Deployment via Single-Area OSPFv2
Step 1: Open Cisco Packet Tracer
Open Cisco Packet Tracer.
Add 2 routers (Cisco 1941).
Add 2 PCs.
Step 2: Connect Devices
Select Connections → Automatically Choose Connection Type (⚡).
Connect the devices as follows:
PC0 (FastEthernet0) → Router 1 (G0/0)
Router 1 (G0/1) → Router 2 (G0/1)
Router 2 (G0/0) → PC1 (FastEthernet0)
Topology:
PC0 — Router 1 — Router 2 — PC1
Step 3: Configure PC0
Click PC0 → Desktop → IP Configuration → Static.
IP Address: 192.168.1.2
Subnet Mask: 255.255.255.0
Default Gateway: 192.168.1.1
Step 4: Configure PC1
Click PC1 → Desktop → IP Configuration → Static.
IP Address: 192.168.2.2
Subnet Mask: 255.255.255.0
Default Gateway: 192.168.2.1
Step 5: Configure Router 1
Click Router 1 → CLI.
If the initial configuration dialog appears, type no and press Enter.
enable
configure terminal

interface g0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit

interface g0/1
ip address 10.0.0.1 255.255.255.0
no shutdown
exit

router ospf 1
network 192.168.1.0 0.0.0.255 area 0
network 10.0.0.0 0.0.0.255 area 0
end
Step 6: Configure Router 2
Click Router 2 → CLI.
If the initial configuration dialog appears, type no and press Enter.
enable
configure terminal

interface g0/0
ip address 192.168.2.1 255.255.255.0
no shutdown
exit

interface g0/1
ip address 10.0.0.2 255.255.255.0
no shutdown
exit

router ospf 1
network 192.168.2.0 0.0.0.255 area 0
network 10.0.0.0 0.0.0.255 area 0
end
Wait until all connections become green and OSPF establishes adjacency.
Step 7: Verify Configuration
Execute the following commands on both routers:
show ip interface brief
show ip ospf neighbor
show ip route
Check for routes marked with O in the routing table.
Step 8: Test Connectivity
Click PC0 → Desktop → Command Prompt.
ping 192.168.2.2
Click PC1 → Desktop → Command Prompt.
ping 192.168.1.2
Verify that successful ping replies are received. If the first ping fails, wait a few seconds and retry.
Step 9: Save Configuration
Execute the following command on both routers:
copy running-config startup-config
Press Enter to confirm the destination filename.
Press Ctrl + S to save the Packet Tracer file.
Practical completed successfully after verification.
```
