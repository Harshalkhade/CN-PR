# 15 IPv4 Subnetting

## Aim

Implement Subnetting and Test IP Addressing Schemes using a packet tracer tool.

## Procedure

Practical 15 – IPv4 Subnetting in Cisco Packet Tracer

#### 1. Open Cisco Packet Tracer

Open Cisco Packet Tracer.

Create a new workspace.

#### 2. Add Devices

Go to End Devices → Add 2 PCs.

Go to Network Devices → Switches → Add 2 switches (2960).

Go to Network Devices → Routers → Add 1 router (1941).

#### 3. Connect Devices

Click Connections (⚡) → Copper Straight-Through.

Connect the devices as follows:

| Device 1 | Port on Device 1 | Device 2 | Port on Device 2 |
| --- | --- | --- | --- |
| PC0 | FastEthernet0 | Switch0 | Fa0/1 |
| Switch0 | Fa0/2 | Router0 | G0/0 |
| Router0 | G0/1 | Switch1 | Fa0/2 |
| Switch1 | Fa0/1 | PC1 | FastEthernet0 |

**Topology**

```text
PC0 — Switch0 — Router0 — Switch1 — PC1
```

#### 4. Calculate Subnetting

- Network Address: 192.168.1.0/24
- Required Subnets: 4
- Borrowed Bits: 2
- New Prefix: /26
- Subnet Mask: 255.255.255.192
- Block Size: 256 − 192 = 64
- Usable Hosts: 64 − 2 = 62

| Subnet | Network | Usable Range | Broadcast |
| --- | --- | --- | --- |
| 1 | .0 | .1–.62 | .63 |
| 2 | .64 | .65–.126 | .127 |
| 3 | .128 | .129–.190 | .191 |
| 4 | .192 | .193–.254 | .255 |

#### 5. Configure PC0

Click PC0 → Desktop → IP Configuration → Static.

- IP Address: 192.168.1.10
- Subnet Mask: 255.255.255.192
- Default Gateway: 192.168.1.1

#### 6. Configure PC1

Click PC1 → Desktop → IP Configuration → Static.

- IP Address: 192.168.1.70
- Subnet Mask: 255.255.255.192
- Default Gateway: 192.168.1.65

#### 7. Configure Router

Click Router0 → CLI → Press Enter.

If the initial configuration dialog appears, type no.

Enter the following commands:

```text
enable
configure terminal
interface g0/0
ip address 192.168.1.1 255.255.255.192
no shutdown
exit
interface g0/1
ip address 192.168.1.65 255.255.255.192
no shutdown
exit
end
```

#### 8. Verify Router Configuration

Enter the following commands:

```text
show ip interface brief
show ip route
```

Check that both interfaces are up/up and both subnets are directly connected.

#### 9. Test Connectivity from PC0

Click PC0 → Desktop → Command Prompt.

```text
ping 192.168.1.1
ping 192.168.1.70
```

#### 10. Test Connectivity from PC1

Click PC1 → Desktop → Command Prompt.

```text
ping 192.168.1.65
ping 192.168.1.10
```

Expected output: Reply received successfully.

If the first ping fails, wait a few seconds and try again.

#### 11. Observe Packets in Simulation Mode

Click Simulation Mode.

Click Edit Filters.

Select ARP and ICMP.

Click Add Simple PDU (envelope icon).

Click PC0 and then PC1.

Click Capture/Forward repeatedly.

Observe packet transmission between both subnets.

#### 12. Test Incorrect Subnet Mask

Open PC0 → Desktop → IP Configuration.

Temporarily change the subnet mask to 255.255.255.0.

Open Command Prompt.

```text
ping 192.168.1.70
```

If the ping still succeeds due to Proxy ARP, enter the following router commands, if supported:

```text
enable
configure terminal
interface g0/0
no ip proxy-arp
end
```

Retry the ping.

Restore the PC0 subnet mask to 255.255.255.192 and verify connectivity again.

#### 13. Save the Practical

Open Router CLI.

Enter:

```text
copy running-config startup-config
```

Press Enter when prompted.

Go to File → Save As.

Save as Practical15.pkt.
