package main;

public class Classic {
	public static void main(String[] args) {
		double amount = 100.0;
		double balance = 150.0;
		double dailyLimit = 300.0;
		boolean isIdentityVerified = true;
		boolean isAccountActive = true;
		double dailyWithdrawalTotal = 50.0;

		if (processWithdrawal(amount, balance, dailyLimit, isIdentityVerified, isAccountActive, dailyWithdrawalTotal)) {
			System.out.println("Saque aprovado.");
		} else {
			System.out.println("Saque recusado.");
		}
	}

	public static boolean processWithdrawal(double amount, double balance, double dailyLimit,
			boolean isIdentityVerified, boolean isAccountActive, double dailyWithdrawalTotal) {
		if (isAccountActive) {
			if (isIdentityVerified) {
				if (balance >= amount) {
					double transactionFee = 1.5;
					double totalWithFee = amount + transactionFee;
					if (balance >= totalWithFee) {
						if ((dailyWithdrawalTotal + amount) <= dailyLimit) {
							if (amount % 10 == 0) {
								double minimumWithdrawal = 20.0;
								if (amount >= minimumWithdrawal) {
									double maxTransactionLimit = 500.0;
									if (amount <= maxTransactionLimit) {
										System.out.println("Todas as verificações passaram. Saque autorizado.");
										return true;
									} else {
										System.out.println("Falha: Limite máximo por transação excedido.");
										return false;
									}
								} else {
									System.out
											.println("Falha: Valor mínimo para saque é de " + minimumWithdrawal + ".");
									return false;
								}
							} else {
								System.out.println("Falha: O valor do saque deve ser múltiplo de 10.");
								return false;
							}
						} else {
							System.out.println("Falha: Limite diário excedido.");
							return false;
						}
					} else {
						System.out.println("Falha: Saldo insuficiente após aplicação da taxa de transação.");
						return false;
					}
				} else {
					System.out.println("Falha: Saldo insuficiente.");
					return false;
				}
			} else {
				System.out.println("Falha: Identidade não verificada.");
				return false;
			}
		} else {
			System.out.println("Falha: A conta está inativa.");
			return false;
		}
	}
}