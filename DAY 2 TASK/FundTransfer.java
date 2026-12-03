
class FundTransfer {

    double senderBalance = 50000;

    // 1. NEFT Transfer
    void Transfer(long accountNumber, double amount) {

        if (amount <= senderBalance) {
            senderBalance = senderBalance - amount;

            System.out.println("NEFT Transfer Successful");
            System.out.println("Account Number: " + accountNumber);
            System.out.println("Amount: " + amount);
            System.out.println("Transaction Fee: 0");
            System.out.println("Remaining Balance: " + senderBalance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 2. UPI Transfer
    void Transfer(String upiId, double amount) {

        if (amount > 100000) {
            System.out.println("Amount Rejected");
        } else if (amount <= senderBalance) {
            senderBalance = senderBalance - amount;

            System.out.println("UPI Transfer Successful");
            System.out.println("UPI ID: " + upiId);
            System.out.println("Amount: " + amount);
            System.out.println("Remaining Balance: " + senderBalance);
        } else {
            System.out.println("Insufficient Balance");
        }
    }

    // 3. IMPS / NEFT Transfer
    void Transfer(long accountNo, double amount, boolean isImmediate) {

        if (isImmediate) {

            double transactionFee = 5;
            double gst = amount * 18 / 100;
            double totalFee = transactionFee + gst;
            double totalAmount = amount + totalFee;

            if (totalAmount <= senderBalance) {

                senderBalance = senderBalance - totalAmount;

                System.out.println("IMPS Transfer Successful");
                System.out.println("Account Number: " + accountNo);
                System.out.println("Amount: " + amount);
                System.out.println("Transaction Fee: " + transactionFee);
                System.out.println("GST: " + gst);
                System.out.println("Total Deduction: " + totalAmount);
                System.out.println("Remaining Balance: " + senderBalance);

            } else {
                System.out.println("Insufficient Balance");
            }

        } else {
            Transfer(accountNo, amount);
        }
    }

    // 4. Mobile Wallet Transfer
    void Transfer(String mobileNo, int amount) {

        if (amount <= senderBalance) {

            senderBalance = senderBalance - amount;

            System.out.println("Mobile Wallet Transfer Successful");
            System.out.println("Mobile Number: " + mobileNo);
            System.out.println("Amount: " + amount);
            System.out.println("Remaining Balance: " + senderBalance);

        } else {
            System.out.println("Insufficient Balance");
        }
    }

    public static void main(String[] args) {

        FundTransfer obj = new FundTransfer();

        obj.Transfer(123456789L, 5000.0);

        obj.Transfer("user@upi", 2000.0);

        obj.Transfer(987654321L, 10000.0, true);

        obj.Transfer(987654321L, 3000.0, false);

        obj.Transfer("9876543210", 1500);
    }
}
