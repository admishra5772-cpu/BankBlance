package in.sp.bnk;

import java.util.Scanner;

public class Main {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);

        SavingsAccount acc = new SavingsAccount("101", "Adarsh", 1000, 5.0);
        acc.displayBalance();

        System.out.print("Enter deposit amount: ");
        double dep = sc.nextDouble();
        acc.deposit(dep);
        acc.displayBalance();

        System.out.print("Enter withdraw amount: ");
        double wd = sc.nextDouble();
        acc.withdraw(wd);
        acc.displayBalance();

        acc.addInterest();
        acc.displayBalance();

        sc.close();
    }
}

