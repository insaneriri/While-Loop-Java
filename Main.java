// Digit Count

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a positive integer: ");
        int number = input.nextInt();
        
        int count = 0;
        
        while (number > 0) {
            number = number / 10;
            count++;
        }
        
        System.out.println("Number of digits: " + count);
        
    }
}

// While Loop Counting

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int n = input.nextInt();
        
        int i = 1;
        while (i <= n) {
            System.out.println(i);
            i++;
        }
    }
}

// Even Number Printer

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a positive integer: ");
        int n = input.nextInt();
        
        int i = 2;
        while (i <= n) {
            if (i % 2 == 0) {
            System.out.println(i);
            }
            i++;
        }
    }
}

// Square Numbers

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter a number: ");
        int number = input.nextInt();
        
        int i = 1;
        while (i <= number) {
            System.out.println(i * i);
            i++;
        }
    }
}

Sum of Digits

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner input = new Scanner(System.in);
        
        System.out.print("Enter an integer: ");
        int num = input.nextInt();
        
        int sum = 0;
        while (num != 0) {
            sum = sum + (num % 10);
            num = num / 10;
        }
        
        System.out.println("Sum of digits: " + sum);
        
    }
}
