package OOPS;

import java.util.Scanner;

class User {
    String name;
    String email;
    long phno;
    String address;
    long accountNum;
    double balance;

    public User(String name, String email, long phno, String address, long accountNum, double balance) {
        this.name = name;
        this.email = email;
        this.phno = phno;
        this.address = address;
        this.accountNum = accountNum;
        this.balance = balance;
    }
    public void withdraw(double amount) {
        if(amount <= balance) {
            balance -= amount;
            System.out.println("Amount withdrawl successfully");
        }
        else {
            System.out.println("Insufficient Balance");
        }
    }

    public void deposite(double amount) {
        balance += amount;
        System.out.println("Amound added successfully");
    }

    public void checkBalance() {
        System.out.println("The balance is: " + balance);
    }
}
public class BankProject {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        System.out.println("User numbers: ");
        int numOfUser = sc.nextInt();

        User[] ur = new User[numOfUser];
        for(int i=0; i<ur.length; i++) {
            sc.nextLine();
            System.out.println("User Name: ");
            String name = sc.nextLine();
            System.out.println("Email: ");
            String email = sc.next();
            System.out.println("Phone no.: ");
            long phno = sc.nextLong();
            sc.nextLine();
            System.out.println("Address: ");
            String address = sc.nextLine();
            System.out.println("Account Number: ");
            long accountNum = sc.nextLong();
            System.out.println("Amount: ");
            double balance = sc.nextDouble();
            ur[i] = new User(name,email,phno,address,accountNum,balance);
            System.out.println("User added Successfully: ");
        }
        char c = ' ';
        do{
            System.out.println("Press 1 for Withdrawl: ");
            System.out.println("Press 2 for Deposite: ");
            System.out.println("Press 3 for Check Balance: ");
            int userInput = sc.nextInt();
            System.out.println("Provide bank account number: ");
            long bankAccountNumber = sc.nextLong();
            User u = null;
            for(int i=0; i<ur.length; i++) {
                if(ur[i].accountNum == bankAccountNumber) {
                    u = ur[i];
                }
            }
            if(u == null) {
                System.out.println("Invalid account number");
            } else {
                switch (userInput) {
                    case 1: {
                        System.out.println("provide the amount: ");
                        u.withdraw(sc.nextDouble());
                        break;
                    }
                    case 2: {
                        System.out.println("provide the amount: ");
                        u.deposite(sc.nextDouble());
                        break;
                    }
                    case 3: {
                        System.out.println("The balance is: ");
                        u.checkBalance();
                        break;
                    }
                    default:{
                        System.out.println("Invalid input");
                        break;
                    }
                }
            }
            System.out.println("Press 'Y' or 'y' to continue again or else press any other key: ");
            c = sc.next().charAt(0);
        } while (c == 'Y' || c == 'y');
        System.out.println("Thank You..");
    }
}
