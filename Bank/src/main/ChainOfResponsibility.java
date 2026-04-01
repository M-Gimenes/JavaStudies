package main;

import withdraw.*;

public class ChainOfResponsibility {
	public static void main(String[] args) {
        WithdrawalHandler accountStatusHandler = new AccountStatusHandler();
        WithdrawalHandler identityVerificationHandler = new IdentityVerificationHandler();
        WithdrawalHandler balanceHandler = new BalanceHandler();
        WithdrawalHandler transactionFeeHandler = new TransactionFeeHandler();
        WithdrawalHandler dailyLimitHandler = new DailyLimitHandler();
        WithdrawalHandler multipleOfTenHandler = new MultipleOfTwoHandler();
        WithdrawalHandler minimumWithdrawalHandler = new MinimumWithdrawalHandler();
        WithdrawalHandler transactionLimitHandler = new TransactionLimitHandler();

        accountStatusHandler.setNextHandler(identityVerificationHandler);
        identityVerificationHandler.setNextHandler(balanceHandler);
        balanceHandler.setNextHandler(transactionFeeHandler);
        transactionFeeHandler.setNextHandler(dailyLimitHandler);
        dailyLimitHandler.setNextHandler(multipleOfTenHandler);
        multipleOfTenHandler.setNextHandler(minimumWithdrawalHandler);
        minimumWithdrawalHandler.setNextHandler(transactionLimitHandler);

        double amount = 100.0;
        double balance = 150.0;
        double dailyLimit = 300.0;
        boolean isIdentityVerified = true;
        boolean isAccountActive = true;
        double dailyWithdrawalTotal = 50.0;

        if (accountStatusHandler.handle(amount, balance, dailyLimit, isIdentityVerified, isAccountActive, dailyWithdrawalTotal)) {
            System.out.println("Saque aprovado.");
        } else {
            System.out.println("Saque recusado.");
        }
    }
}