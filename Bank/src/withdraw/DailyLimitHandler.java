package withdraw;

public class DailyLimitHandler extends WithdrawalHandler{
	@Override
	public boolean handle(double amount, double balance, double dailyLimit, boolean isIdentityVerified,
			boolean isAccountActive, double dailyWithdrawalTotal) {
		if ((dailyWithdrawalTotal + amount) > dailyLimit) {
			System.out.println("Falha: Limite diário excedido.");
			return false;
		}
		return nextHandler != null
				? nextHandler.handle(amount, balance, dailyLimit, isIdentityVerified, isAccountActive,
						dailyWithdrawalTotal)
				: true;
	}
}
