package thread;

import exception.InvalidAccountException;
import service.InterestCalculator;

public class InterestThread extends Thread {

    private long accountNumber;
    private double interestRate;

    public InterestThread(long accountNumber, double interestRate) {

        this.accountNumber = accountNumber;
        this.interestRate = interestRate;
    }

    @Override
    public void run() {

        InterestCalculator calculator = new InterestCalculator();

        try {

            System.out.println("\nInterest Calculation Started...");

            calculator.calculateInterest(accountNumber, interestRate);

            System.out.println("Interest Calculation Completed.");

        } catch (InvalidAccountException e) {

            System.out.println(e.getMessage());

        } catch (Exception e) {

            e.printStackTrace();
        }
    }
}