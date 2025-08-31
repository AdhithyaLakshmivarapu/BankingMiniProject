package src;
import java.util.Scanner;

class BankAccount {
    long AccountNumber;
    String AccountHolderName;
    Double Balance;

    BankAccount(long accno, String name, double bal) {
        AccountNumber = accno;
        AccountHolderName = name;
        Balance = bal;
    }

    void deposit(double amount) {
        Balance += amount;
        System.out.println("Amount Deposited Successfully");
    }

    void withdraw(double amount) {
        if (amount <= Balance) {
            Balance -= amount;
            System.out.println("Withdrawal Success!");
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    void CheckBalance() {
        System.out.println("The Balance Amount: " + Balance);
    }
}

class RWOBankingApp {
    public static void main(String[] args) {
        Scanner sc = new Scanner(System.in);
        int count = 0;
        BankAccount[] account = new BankAccount[10];

        while (true) {
            System.out.println("------BANKING SYSTEM MENU------");
            System.out.println("1. Create Account");
            System.out.println("2. Deposit");
            System.out.println("3. Withdraw");
            System.out.println("4. Check Balance");
            System.out.println("5. EXIT\n");

            System.out.println("Enter Your Choice:");
            int choice = sc.nextInt();

            switch (choice) {
                case 1:
                    System.out.println("Enter Account Number:");
                    long accno = sc.nextLong();
                    sc.nextLine();
                    System.out.println("Enter Name:");
                    String name = sc.nextLine();
                    System.out.println("Enter Initial Deposit Amount:");
                    double bal = sc.nextDouble();
                    account[count] = new BankAccount(accno, name, bal);
                    count++;
                    System.out.println("Account Created Successfully");
                    break;

                case 2:
                    System.out.println("Enter Account Number:");
                    long daccno = sc.nextLong();
                    System.out.println("Enter Deposit Amount:");
                    double damount = sc.nextDouble();
                    boolean foundDeposit = false;
                    for (int i = 0; i < count; i++) {
                        if (account[i].AccountNumber == daccno) {
                            account[i].deposit(damount);
                            foundDeposit = true;
                            break;
                        }
                    }
                    if (!foundDeposit)
                        System.out.println("Account not found!");
                    break;

                case 3:
                    System.out.println("Enter Account Number:");
                    long waccount = sc.nextLong();
                    System.out.println("Enter Withdraw Amount:");
                    double wamount = sc.nextDouble();
                    boolean foundWithdraw = false;
                    for (int i = 0; i < count; i++) {
                        if (account[i].AccountNumber == waccount) {
                            account[i].withdraw(wamount);
                            foundWithdraw = true;
                            break;
                        }
                    }
                    if (!foundWithdraw)
                        System.out.println("Account not found!");
                    break;

                case 4:
                    System.out.println("Enter Account Number:");
                    long caccno = sc.nextLong();
                    boolean foundCheck = false;
                    for (int i = 0; i < count; i++) {
                        if (account[i].AccountNumber == caccno) {
                            account[i].CheckBalance();
                            foundCheck = true;
                            break;
                        }
                    }
                    if (!foundCheck)
                        System.out.println("Account not found!");
                    break;

                case 5:
                    System.out.println("Thanks For Using Banking Services");
                    sc.close();
                    System.exit(0);
            }
        }
    }
}
