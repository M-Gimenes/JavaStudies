package withdraw;

public class MultipleOfTwoHandler extends WithdrawalHandler {
	@Override
	public boolean handle(double amount, double balance, double dailyLimit, boolean isIdentityVerified,
			boolean isAccountActive, double dailyWithdrawalTotal) {
		if (amount % 2 != 0) {
			System.out.println("Falha: O valor do saque deve ser múltiplo de 10.");
			return false;
		}
		return nextHandler != null
				? nextHandler.handle(amount, balance, dailyLimit, isIdentityVerified, isAccountActive,
						dailyWithdrawalTotal)
				: true;
	}
}