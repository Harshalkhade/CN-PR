// Write a program in C++/JAVA to implement –
//  Unipolar NRZ, Polar 
// NRZ, NRZ Inverted, Bipolar Encoding
//  Manchester Encoding and Differential Manchester Encoding. 

#include <iostream>
#include <string>
using namespace std;

int main()
{
    string bits;
    int level;

    cout << "Enter binary data: ";
    cin >> bits;

    // 1. Unipolar NRZ
    cout << "\nUnipolar NRZ: ";

    for (char bit : bits)
    {
        if (bit == '1')
            cout << "1 ";
        else
            cout << "0 ";
    }

    // 2. Polar NRZ
    cout << "\nPolar NRZ: ";

    for (char bit : bits)
    {
        if (bit == '1')
            cout << "1 ";
        else
            cout << "-1 ";
    }

    // 3. NRZ Inverted
    cout << "\nNRZ Inverted: ";
    level = -1;

    for (char bit : bits)
    {
        if (bit == '1')
            level = -level;

        cout << level << " ";
    }

    // 4. Bipolar AMI
    cout << "\nBipolar AMI: ";
    level = 1;

    for (char bit : bits)
    {
        if (bit == '1')
        {
            cout << level << " ";
            level = -level;
        }
        else
            cout << "0 ";
    }

    // 5. Manchester Encoding
    cout << "\nManchester: ";

    for (char bit : bits)
    {
        if (bit == '1')
            cout << "-1 1 ";
        else
            cout << "1 -1 ";
    }

    // 6. Differential Manchester
    cout << "\nDifferential Manchester: ";
    level = -1;

    for (char bit : bits)
    {
        if (bit == '0')
            level = -level;

        cout << level << " ";

        level = -level;

        cout << level << " ";
    }

    return 0;
}
