package withdraw;

public abstract class WithdrawalHandler {
	protected WithdrawalHandler nextHandler;

	public void setNextHandler(WithdrawalHandler nextHandler) {
		this.nextHandler = nextHandler;
	}

	public abstract boolean handle(double amount, double balance, double dailyLimit, boolean isIdentityVerified,
			boolean isAccountActive, double dailyWithdrawalTotal);
}