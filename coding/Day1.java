//1. Sort in ascending order
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.print("Enter n: ");
        int n = sc.nextInt();
        int[] a = new int[n];
        System.out.println("Enter numbers:");
        for (int i = 0; i < n; i++) {
            a[i] = sc.nextInt();
        }
        for (int i = 0; i < n - 1; i++) {
            for (int j = 0; j < n - 1 - i; j++) {
                if (a[j] > a[j + 1]) {
                    int temp = a[j];
                    a[j] = a[j + 1];
                    a[j + 1] = temp;
                }
            }
        }
        System.out.println("Ascending order:");
        for (int i = 0; i < n; i++) {
            System.out.print(a[i] + " ");
        }
    }
}

//2. Prime numbers up to 100
public class Main {
    public static void main(String[] args) {
        for (int i = 2; i <= 100; i++) {
            int flag = 0;
            for (int j = 2; j < i; j++) {
                if (i % j == 0) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                System.out.print(i + " ");
            }
        }
    }
}

//3. The nth prime number

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int count = 0;
        int num = 2;
        while (count < n) {
            int flag = 0;
            for (int j = 2; j < num; j++) {
                if (num % j == 0) {
                    flag = 1;
                    break;
                }
            }
            if (flag == 0) {
                count++;
            }
            if (count == n) {
                System.out.println(num);
                break;
            }
            num++;
        }
    }
}


//4. The nth Fibonacci number

import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        int a = 0, b = 1;
        if (n == 1) {
            System.out.println(a);
        }
        else {
            for (int i = 2; i <= n; i++) {
                int c = a + b;
                a = b;
                b = c;
            }
            System.out.println(a);
        }
    }
}



//5. Sum of powers
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int n = sc.nextInt();
        long sum = 0;
        for (int i = 2; i <= n; i++) {
            long power = 1;
            for (int j = 1; j <= i; j++) {
                power = power * i;
            }
            sum = sum + power;
        }
        System.out.println(sum);
    }
}


//6. Loan EMI
public class Main {
    public static void main(String[] args) {

        double p = 1000000;
        double arate = 8.65;
        int years = 10;
        double r = arate / (12 * 100);
        int n = years * 12;
        double emi = (p * r * Math.pow(1 + r, n))
                   / (Math.pow(1 + r, n) - 1);
        System.out.printf("Monthly EMI: Rs. %.2f", emi);
    }
}


//7. Rotate the word ELEPHANT
public class Main {
    public static void main(String[] args) {
        String s = "ELEPHANT";
        for (int i = 0; i < 8; i++) {
            System.out.println(s);
            char first = s.charAt(0);
            s = s.substring(1) + first;
        }
    }
}

//8. Centered triangle of stars
public class Main {
    public static void main(String[] args) {
        int n = 5;
        for (int i = 1; i <= n; i++) {
            for (int j = 1; j <= n - i; j++) {
                System.out.print(" ");
            }
            for (int j = 1; j <= 2 * i - 1; j++) {
                System.out.print("*");
            }
            System.out.println();
        }
    }
}


//9. Second-smallest number
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int m = sc.nextInt();
        int small = Integer.MAX_VALUE;
        int secsmall = Integer.MAX_VALUE;
        for (int i = 1; i <= m; i++) {
            int num = sc.nextInt();
            if (num < small) {
                secsmall = small;
                small = num;
            }
            else if (num > small &&
                     num < secsmall) {

                secsmall = num;
            }
        }

        if (secsmall == Integer.MAX_VALUE) {
            System.out.println("No second smallest value");
        }
        else {
            System.out.println("Second smallest: " + secsmall);
        }
    }
}


//10. Reverse a number
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        long num = sc.nextLong();
        long rev = 0;
        while (num != 0) {
            long digit = num % 10;
            rev = rev * 10 + digit;
            num = num / 10;
        }
        System.out.println(rev);
    }
}

//11. Number to Word conversion
import java.util.Scanner;
public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        String[] ones = {
            "Zero", "One", "Two", "Three", "Four",
            "Five", "Six", "Seven", "Eight", "Nine",
            "Ten", "Eleven", "Twelve", "Thirteen",
            "Fourteen", "Fifteen", "Sixteen",
            "Seventeen", "Eighteen", "Nineteen"
        };
        String[] tens = {
            "", "", "Twenty", "Thirty", "Forty",
            "Fifty", "Sixty", "Seventy", "Eighty", "Ninety"
        };
        int n = sc.nextInt();
        if (n >= 1000 && n <= 9999) {
            int thousand = n / 1000;
            int hundred = (n / 100) % 10;
            int lasttwo = n % 100;
            System.out.print(ones[thousand] + " Thousand ");
            if (hundred != 0) {
                System.out.print(ones[hundred] + " Hundred ");
            }
            if (lasttwo >= 20) {
                System.out.print(tens[lasttwo / 10] + " ");
                if (lasttwo % 10 != 0) {
                    System.out.print(ones[lasttwo % 10]);
                }
            }
            else if (lasttwo > 0) {
                System.out.print(ones[lasttwo]);
            }
        }
        else {
            System.out.println("Invalid");
        }
    }
}

