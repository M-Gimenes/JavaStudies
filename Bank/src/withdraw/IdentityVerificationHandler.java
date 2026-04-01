package withdraw;

public class IdentityVerificationHandler extends WithdrawalHandler{
	@Override
	public boolean handle(double amount, double balance, double dailyLimit, boolean isIdentityVerified,
			boolean isAccountActive, double dailyWithdrawalTotal) {
		if (!isIdentityVerified) {
			System.out.println("Falha: Identidade não verificada.");
			return false;
		}
		return nextHandler != null
				? nextHandler.handle(amount, balance, dailyLimit, isIdentityVerified, isAccountActive,
						dailyWithdrawalTotal)
				: true;
	}
}
