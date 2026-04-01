package withdraw;

public class TransactionFeeHandler extends WithdrawalHandler {
	private static final double TRANSACTION_FEE = 1.5;

	@Override
	public boolean handle(double amount, double balance, double dailyLimit, boolean isIdentityVerified,
			boolean isAccountActive, double dailyWithdrawalTotal) {
		double totalWithFee = amount + TRANSACTION_FEE;
		if (balance < totalWithFee) {
			System.out.println("Falha: Saldo insuficiente após aplicação da taxa de transação.");
			return false;
		}
		return nextHandler != null
				? nextHandler.handle(amount, balance, dailyLimit, isIdentityVerified, isAccountActive,
						dailyWithdrawalTotal)
				: true;
	}
}