package withdraw;

public class TransactionLimitHandler extends WithdrawalHandler {
	private static final double MAX_TRANSACTION_LIMIT = 500.0;

	@Override
	public boolean handle(double amount, double balance, double dailyLimit, boolean isIdentityVerified,
			boolean isAccountActive, double dailyWithdrawalTotal) {
		if (amount > MAX_TRANSACTION_LIMIT) {
			System.out.println("Falha: Limite máximo por transação excedido.");
			return false;
		}
		return nextHandler != null
				? nextHandler.handle(amount, balance, dailyLimit, isIdentityVerified, isAccountActive,
						dailyWithdrawalTotal)
				: true;
	}
}
