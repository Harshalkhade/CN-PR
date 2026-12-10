# 02 Small Networks and Cisco Configuration

## Aim

Setting up small computer networks and Hands on networking commands:
Set up a small wired and wireless network of 2 to 4 computers using Hub/Switch/Access point. It includes installation of LAN Cards, Preparation of Cables/ Installation and Configuration of Access Point, Assigning unique IP addresses and use of ping utility. Hands on for network commands - ping, pathping, ipconfig/ifconfig, arp, netstat, nbtstat, nslookup, route, traceroute/tracert, nmap.

Switch and Router Configuration using Cisco Packet Tracer and Switch Port Assignment.

## Procedure

### Small wired or wireless network

Connect two to four PCs to a switch by Ethernet or associate them with the same Wi-Fi access point. For an isolated lab, assign unique addresses such as 192.168.1.11 and 192.168.1.12 with mask 255.255.255.0. Verify with ipconfig or ifconfig, then ping the other lab PC.

- ping: Checks network connectivity between two devices.
- pathping: Displays the network path and packet loss at each hop.
- ipconfig / ifconfig: Displays IP address and network configuration.
- arp: Displays the mapping between IP addresses and MAC addresses.
- netstat: Displays active network connections and listening ports.
- nbtstat: Displays NetBIOS names and statistics.
- nslookup: Performs DNS lookup to find IP addresses or domain names.
- route: Displays or modifies the routing table.
- tracert / traceroute: Displays the path from source to destination.
- nmap: Discovers network devices, open ports and running services.

### Cisco Packet Tracer

#### 1. Open Cisco Packet Tracer

Open Cisco Packet Tracer and create a new project.

#### 2. Add network devices

- 1 Router – 2911
- 2 Switches – 2960
- 4 Computers – PC-PT

#### 3. Create network topology

```text
                  Router0
                 /       \
             G0/0         G0/1
               /             \
          Switch0           Switch1
           /    \            /    \
         PC0    PC1        PC2    PC3
```

#### 4. Connect all devices

Select Connections → Copper Straight-Through Cable.

| Device 1 | Port on Device 1 | Device 2 | Port on Device 2 |
| --- | --- | --- | --- |
| PC0 | Fa0 | Switch0 | Fa0/1 |
| PC1 | Fa0 | Switch0 | Fa0/2 |
| PC2 | Fa0 | Switch1 | Fa0/1 |
| PC3 | Fa0 | Switch1 | Fa0/2 |
| Router0 | G0/0 | Switch0 | G0/1 |
| Router0 | G0/1 | Switch1 | G0/1 |

#### 5. Assign IP addresses

Click on each PC → Desktop → IP Configuration → Static.

| PC | IP Address | Default Gateway |
| --- | --- | --- |
| PC0 | 192.168.1.2 | 192.168.1.1 |
| PC1 | 192.168.1.3 | 192.168.1.1 |
| PC2 | 192.168.2.2 | 192.168.2.1 |
| PC3 | 192.168.2.3 | 192.168.2.1 |

Subnet Mask for all PCs:

255.255.255.0

#### 6. Configure Router0

Click Router0 → CLI.

If the initial configuration dialog appears, type no and press Enter.

Execute the following commands:

```text
enable
configure terminal
interface g0/0
ip address 192.168.1.1 255.255.255.0
no shutdown
exit
interface g0/1
ip address 192.168.2.1 255.255.255.0
no shutdown
exit
end
write memory
```

#### 7. Verify router configuration

```text
show ip interface brief
show ip route
```

Ensure both configured interfaces show up/up.

#### 8. Configure Switch0 and assign ports

Click Switch0 → CLI.

```text
enable
configure terminal
hostname SW1
interface range fa0/1-2
switchport mode access
switchport access vlan 1
no shutdown
exit
interface vlan 1
ip address 192.168.1.10 255.255.255.0
no shutdown
exit
ip default-gateway 192.168.1.1
end
write memory
```

#### 9. Configure Switch1 and assign ports

Click Switch1 → CLI.

```text
enable
configure terminal
hostname SW2
interface range fa0/1-2
switchport mode access
switchport access vlan 1
no shutdown
exit
interface vlan 1
ip address 192.168.2.10 255.255.255.0
no shutdown
exit
ip default-gateway 192.168.2.1
end
write memory
```

#### 10. Verify switch configuration

Execute the following commands on both switches:

```text
show vlan brief
show interfaces status
show ip interface brief
show mac address-table
```

#### 11. Test network connectivity

Click PC0 → Desktop → Command Prompt.

```text
ping 192.168.1.3
ping 192.168.1.1
ping 192.168.2.2
ping 192.168.2.3
ping 192.168.1.10
ping 192.168.2.10
```

If replies are received, the network is configured successfully.

If the first ping fails, wait a few seconds and try again.

#### 12. Save the practical

Go to File → Save As.

Save the file as:

`Practical_1B.pkt`
