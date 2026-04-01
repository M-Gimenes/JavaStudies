package withdraw;

public class BalanceHandler extends WithdrawalHandler {
	@Override
	public boolean handle(double amount, double balance, double dailyLimit, boolean isIdentityVerified,
			boolean isAccountActive, double dailyWithdrawalTotal) {
		if (balance < amount) {
			System.out.println("Falha: Saldo insuficiente.");
			return false;
		}
		return nextHandler != null
				? nextHandler.handle(amount, balance, dailyLimit, isIdentityVerified, isAccountActive,
						dailyWithdrawalTotal)
				: true;
	}
}