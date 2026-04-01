package withdraw;

public class MinimumWithdrawalHandler extends WithdrawalHandler {
	private static final double MINIMUM_WITHDRAWAL = 20.0;

	@Override
	public boolean handle(double amount, double balance, double dailyLimit, boolean isIdentityVerified,
			boolean isAccountActive, double dailyWithdrawalTotal) {
		if (amount < MINIMUM_WITHDRAWAL) {
			System.out.println("Falha: Valor mínimo para saque é de " + MINIMUM_WITHDRAWAL + ".");
			return false;
		}
		return nextHandler != null
				? nextHandler.handle(amount, balance, dailyLimit, isIdentityVerified, isAccountActive,
						dailyWithdrawalTotal)
				: true;
	}
}
