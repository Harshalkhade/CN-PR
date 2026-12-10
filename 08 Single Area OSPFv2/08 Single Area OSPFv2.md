# 08 Single-Area OSPFv2

## Aim

Dynamic Routing Deployment via Single-Area OSPFv2.

## Topology

```text
[PC0] ---------------- [R1] ---------------- [R2] ---------------- [PC1]
       192.168.1.0/24          10.0.0.0/24          192.168.2.0/24
          Left LAN            Router link             Right LAN
```

Think of the network as two small LANs joined by a router link. Both routers advertise their local LAN in **OSPF area 0**. R1 learns how to reach the right LAN from R2, and R2 learns how to reach the left LAN from R1.

| Device | Interface | IPv4 address | Subnet mask | Default gateway |
| --- | --- | --- | --- | --- |
| PC0 | FastEthernet0 | 192.168.1.2 | 255.255.255.0 | 192.168.1.1 |
| R1 | G0/0 | 192.168.1.1 | 255.255.255.0 | — |
| R1 | G0/1 | 10.0.0.1 | 255.255.255.0 | — |
| R2 | G0/1 | 10.0.0.2 | 255.255.255.0 | — |
| R2 | G0/0 | 192.168.2.1 | 255.255.255.0 | — |
| PC1 | FastEthernet0 | 192.168.2.2 | 255.255.255.0 | 192.168.2.1 |

## 1. Build the network

1. Open Cisco Packet Tracer and choose **File > New**.

2. Under **Network Devices > Routers**, place two **1941** routers. Use the router connected to PC0 as R1 and the router connected to PC1 as R2.

3. Under **End Devices**, place two **PC-PT** devices. Arrange them as PC0, R1, R2, PC1.

4. Use **Connections** to cable the ports shown below. To select both exact ports manually, use **Copper Cross-Over** for these direct Ethernet links. If you use **Automatically Choose Connection Type**, check that the resulting ports match the table.

| Local device | Local port | Remote device | Remote port |
| --- | --- | --- | --- |
| PC0 | FastEthernet0 | R1 | GigabitEthernet0/0 |
| R1 | GigabitEthernet0/1 | R2 | GigabitEthernet0/1 |
| R2 | GigabitEthernet0/0 | PC1 | FastEthernet0 |

## 2. Set the PC addresses

1. Click **PC0 > Desktop > IP Configuration**, then choose **Static**. Set the IP address to `192.168.1.2`, subnet mask to `255.255.255.0`, and gateway to `192.168.1.1`.

2. Click **PC1 > Desktop > IP Configuration**, then choose **Static**. Set the IP address to `192.168.2.2`, subnet mask to `255.255.255.0`, and gateway to `192.168.2.1`.

Each PC uses the router port directly connected to it as its default gateway.

## 3. Configure R1

Click the router next to PC0 and open **CLI**. If the initial configuration dialog appears, type `no` and press Enter. Press Enter again if prompted. Enter these commands one line at a time.

```text
enable
configure terminal
hostname R1
interface gigabitEthernet 0/0
 ip address 192.168.1.1 255.255.255.0
 no shutdown
 exit
interface gigabitEthernet 0/1
 ip address 10.0.0.1 255.255.255.0
 no shutdown
 exit
router ospf 1
 router-id 1.1.1.1
 network 192.168.1.0 0.0.0.255 area 0
 network 10.0.0.0 0.0.0.255 area 0
 exit
end
```

## 4. Configure R2

Click the router next to PC1 and open **CLI**. Decline the initial configuration dialog if prompted, then enter these commands.

```text
enable
configure terminal
hostname R2
interface gigabitEthernet 0/0
 ip address 192.168.2.1 255.255.255.0
 no shutdown
 exit
interface gigabitEthernet 0/1
 ip address 10.0.0.2 255.255.255.0
 no shutdown
 exit
router ospf 1
 router-id 2.2.2.2
 network 192.168.2.0 0.0.0.255 area 0
 network 10.0.0.0 0.0.0.255 area 0
 exit
end
```

In each configuration, `no shutdown` turns on the port. The OSPF `network` commands put the matching ports in area 0. The wildcard `0.0.0.255` matches all addresses in that /24 subnet.

Before checking OSPF, test the direct router link from the `R1#` prompt with `ping 10.0.0.2`. If it fails, check that both ends are cabled to G0/1 and enabled.

## 5. Verify the interfaces, neighbor, and routes

Wait for the links to turn green and for OSPF to converge. At the `R1#` and `R2#` prompts, run these commands.

```text
show ip interface brief
show ip ospf neighbor
show ip route
```

| Check | On R1 | On R2 |
| --- | --- | --- |
| Interfaces | G0/0 and G0/1 both show `up/up` | G0/0 and G0/1 both show `up/up` |
| OSPF neighbor | Neighbor ID `2.2.2.2`, address `10.0.0.2`, state starts with `FULL` | Neighbor ID `1.1.1.1`, address `10.0.0.1`, state starts with `FULL` |
| Learned route | `O 192.168.2.0/24` via `10.0.0.2` | `O 192.168.1.0/24` via `10.0.0.1` |

The neighbor state may appear as `FULL/DR` or `FULL/BDR`. The `O` in the routing table identifies a route learned through OSPF within the area.

## 6. Test PC-to-PC connectivity

On **PC0 > Desktop > Command Prompt**, ping the local gateway first, then PC1.

```text
ping 192.168.1.1
ping 192.168.2.2
```

On **PC1 > Desktop > Command Prompt**, ping its local gateway, then PC0.

```text
ping 192.168.2.1
ping 192.168.1.2
```

Expect replies in both directions. Retry if the first ping times out while ARP resolves addresses or the routers finish learning routes.

Follow one ping in Packet Tracer to see the path:

1. Switch to **Simulation** mode and keep **ARP** and **ICMP** selected under **Edit Filters**.

2. Choose **Add Simple PDU** (the envelope), click **PC0**, then click **PC1**.

3. Use **Capture/Forward** to follow the ICMP request from **PC0 → R1 → R2 → PC1** and the reply back. Switch to **Realtime** when finished.

### If a check fails

- **Local gateway ping fails** — Check the PC’s address and mask, the cable, and whether the router’s G0/0 is `up/up`.
- **The OSPF neighbor is missing** — Ping `10.0.0.2` from R1 and `10.0.0.1` from R2. Check that both G0/1 interfaces are up, use the same subnet mask and are matched by the transit network statement in area 0.
- **The routers show a FULL neighbor but the remote LAN is missing** — Check the remote router’s G0/0 address and state, then check its LAN `network` statement.
- **Both remote routes appear but PC-to-PC ping fails** — Recheck the default gateway and subnet mask on both PCs.

## 7. Save the practical

On both routers, run the command below and press Enter to accept the default destination filename.

```text
copy running-config startup-config
```

In Packet Tracer, choose **File > Save As** and save the project as `08 Single Area OSPFv2.pkt`.
