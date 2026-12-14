/**
 * Lab 6 Part 2 - BankAccount class.
 * Keeps track of a savings account's balance and monthly interest rate,
 * plus running totals for deposits, withdraws and interest earned.
 *
 * @author Noelle Dang, ndang006@student.sdccd.edu
 * @version 1.0
 */
public class BankAccount {

    /** current balance (changes with deposits, withdraws and interest) */
    private double balance;

    /** total of all deposits made */
    private double deposit;

    /** total of all withdraws made */
    private double withdraw;

    /** total interest earned */
    private double interest;

    /** monthly interest rate (annual rate / 12) */
    private double monthlyIntRate;

    /**
     * Default constructor - monthly rate is set to 4.4% / 12.
     * Everything else starts at 0 .
     */
    public BankAccount() {
        monthlyIntRate = 0.044 / 12;
    }

    /**
     * Makes an account with a whole dollar starting balance.
     *
     * @param inBalance starting balance in whole dollars
     * @param intRate   annual interest rate as a percen
     */
    public BankAccount(int inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    /**
     * Makes an account with a dollars and cents starting balance.
     *
     * @param inBalance starting balance
     * @param intRate   annual interest rate as a percent
     */
    public BankAccount(double inBalance, double intRate) {
        balance = inBalance;
        monthlyIntRate = intRate / 100 / 12;
    }

    /**
     * Adds a deposit (dollars and cents) to the balance and the deposit total.
     *
     * @param add amount being deposited
     */
    public void makeDeposit(double add) {
        balance += add;
        deposit += add;
    }

    /**
     * Adds a whole dollar deposit to the balance and the deposit total.
     *
     * @param add amount being deposited
     */
    public void makeDeposit(int add) {
        balance += add;
        deposit += add;
    }

    /**
     * Takes a withdraw (dollars and cents) out of the balance
     * and adds it to the withdraw total.
     *
     * @param sub amount being withdrawn
     */
    public void makeWithdraw(double sub) {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Takes a whole dollar withdraw out of the balance
     * and adds it to the withdraw total.
     *
     * @param sub amount being withdrawn
     */
    public void makeWithdraw(int sub) {
        balance -= sub;
        withdraw += sub;
    }

    /**
     * Works out this month's interest and adds it to the balance.
     * Only happens if the balance is more than 0.
     */
    public void calcInterest() {
        if (balance > 0) {
            double monthInterest = balance * monthlyIntRate;
            balance += monthInterest;
            interest += monthInterest;
        }
    }

    /**
     * Gets the current balance.
     *
     * @return the balance
     */
    public double getBalance() {
        return balance;
    }

    /**
     * Gets the total of all deposits.
     *
     * @return total deposits
     */
    public double getDeposit() {
        return deposit;
    }

    /**
     * Gets the total of all withdraws.
     *
     * @return total withdraws
     */
    public double getWithdraw() {
        return withdraw;
    }

    /**
     * Gets the total interest earned.
     *
     * @return total interest
     */
    public double getInterest() {
        return interest;
    }
}
