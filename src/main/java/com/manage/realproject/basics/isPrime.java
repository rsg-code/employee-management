package com.manage.realproject.basics;
// A school method based JAVA program
// to check if a number is prime
class isPrime {

    static boolean isPrimeCheck(int n)
    {
        // Corner case
        if (n <= 1)
            return false;

        // Check from 2 to n-1
        for (int i = 2; i < n; i++)
            if (n % i == 0)
                return false;

        return true;
    }

    // Driver Program
    public static void main(String args[])
    {
        if (isPrimeCheck(11))
            System.out.println(" true");
        else
            System.out.println(" false");
        if (isPrimeCheck(15))
            System.out.println(" true");
        else
            System.out.println(" false");
    }
}