// Write a program for DNS lookup. Given an IP address as input, it should return URL and vice Versa.

// Build with MSVC: cl /EHsc "16 DNS Lookup.cpp" ws2_32.lib
// Or MinGW: g++ "16 DNS Lookup.cpp" -o dns.exe -lws2_32

#include <iostream>
#include <winsock2.h>
#include <ws2tcpip.h>
using namespace std;

int main()
{
    WSADATA wsa;
    if (WSAStartup(MAKEWORD(2, 2), &wsa) != 0) {
        cerr << "Winsock startup failed\n";
        return 1;
    }

    int choice;
    char input[256], output[1025];

    addrinfo hints{}, *result;

    cout << "1. Forward DNS Lookup\n";
    cout << "2. Reverse DNS Lookup\n";
    cout << "Enter choice: ";
    cin >> choice;

    if (choice != 1 && choice != 2)
    {
        cout << "Invalid choice";
        WSACleanup();
        return 1;
    }

    cout << "Enter hostname or IP: ";
    cin.width(256);
    cin >> input;

    hints.ai_family = AF_UNSPEC;
    hints.ai_socktype = SOCK_STREAM;

    if (choice == 2)
        hints.ai_flags = AI_NUMERICHOST;

    if (getaddrinfo(input, NULL, &hints, &result) != 0)
    {
        cout << "Lookup failed";
        WSACleanup();
        return 1;
    }

    int flag;

    if (choice == 1)
        flag = NI_NUMERICHOST;
    else
        flag = NI_NAMEREQD;

    for (addrinfo *p = result; p != NULL; p = p->ai_next)
    {
        if (getnameinfo(p->ai_addr, p->ai_addrlen,
                        output, sizeof(output),
                        NULL, 0, flag) == 0)
        {
            cout << "Result: " << output << endl;
        }
        else
        {
            cout << "No matching result\n";
        }
    }

    freeaddrinfo(result);
    WSACleanup();

    return 0;
}
