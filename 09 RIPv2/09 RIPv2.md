# 09 RIPv2

## Aim

Dynamic Routing Deployment via RIP.

## Procedure

Practical 9 — Dynamic Routing using RIPv2

#### 1. Open Cisco Packet Tracer

Open Cisco Packet Tracer and create a new workspace.

#### 2. Add Devices

- 2 Routers (1941)
- 2 Switches (2960)
- 2 PCs (PC0 and PC1)

#### 3. Connect Devices

Go to Connections → Automatically Choose Connection Type (Lightning icon).

Connect devices as follows:

| From | To |
| --- | --- |
| PC0 | Switch0 |
| Switch0 | Router0 (G0/0) |
| Router0 (G0/1) | Router1 (G0/1) |
| Router1 (G0/0) | Switch1 |
| Switch1 | PC1 |

**Topology**

```text
PC0 — Switch0 — Router0 — Router1 — Switch1 — PC1
```

#### 4. Configure PC0

Click PC0 → Desktop → IP Configuration → Static.

- IP Address: 192.168.10.10
- Subnet Mask: 255.255.255.0
- Default Gateway: 192.168.10.1

#### 5. Configure PC1

Click PC1 → Desktop → IP Configuration → Static.

- IP Address: 192.168.20.10
- Subnet Mask: 255.255.255.0
- Default Gateway: 192.168.20.1

#### 6. Configure Router0

Click Router0 → CLI → Press Enter.

If the initial configuration dialog appears, type no.

Enter the following commands:

```text
enable
configure terminal

interface g0/0
ip address 192.168.10.1 255.255.255.0
no shutdown
exit

interface g0/1
ip address 10.0.0.1 255.255.255.252
no shutdown
exit

router rip
version 2
no auto-summary
network 192.168.10.0
network 10.0.0.0
passive-interface g0/0
end
```

#### 7. Configure Router1

Click Router1 → CLI → Press Enter.

If the initial configuration dialog appears, type no.

Enter the following commands:

```text
enable
configure terminal

interface g0/0
ip address 192.168.20.1 255.255.255.0
no shutdown
exit

interface g0/1
ip address 10.0.0.2 255.255.255.252
no shutdown
exit

router rip
version 2
no auto-summary
network 192.168.20.0
network 10.0.0.0
passive-interface g0/0
end
```

#### 8. Verify Router Interfaces

Run the following command on both routers:

```text
show ip interface brief
```

Check that G0/0 and G0/1 have Status and Protocol as up.

#### 9. Verify Router Connectivity

On Router0:

```text
ping 10.0.0.2
```

On Router1:

```text
ping 10.0.0.1
```

#### 10. Verify RIP Configuration

Run the following commands on both routers:

```text
show ip protocols
show ip route
show ip route rip
```

Check that the remote network is marked with R in the routing table.

#### 11. Test PC-to-PC Communication

Click PC0 → Desktop → Command Prompt.

```text
ping 192.168.20.10
```

Click PC1 → Desktop → Command Prompt.

```text
ping 192.168.10.10
```

Check for successful replies. If the ping fails initially, wait approximately 30 seconds and try again.

#### 12. Save the Practical

Run the following command on both routers:

```text
copy running-config startup-config
```

Press Enter when asked for the destination filename.

Go to File → Save As.

Save the file as Practical_9_RIPv2.pkt.

#### Quick Memorization

Topology → IP Configuration → Router Configuration → RIP → Verify → Ping → Save

#### Useful CLI Hints

- ? — Display available commands.
- TAB — Auto-complete commands.
- Up Arrow — Retrieve previous commands.
- show ip interface brief — Check interface names and status.
- show running-config — Check current configuration.

Note: If the router interface names differ, use the actual interface names shown in Cisco Packet Tracer.
