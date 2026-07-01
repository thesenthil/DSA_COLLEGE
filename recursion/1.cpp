/*returnType functionName(parameters)
{
    // Base Case
    if(condition)
        return value;

    // Recursive Call
    return functionName(smaller_problem);
}
    */ 


    // Example:printing number from 1 to n using recursion
#include <iostream>
using namespace std;

void print(int n)
{
    if(n == 0)
        return;

    print(n - 1);
    cout << n << " ";
}

int main()
{
    print(5);
} 