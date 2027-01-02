package wallet;

import java.math.BigDecimal;
import wallet.model.Conta;

public class Main {

	public static void main(String[] args) {
		Conta A=new Conta("001", "eu");
		Conta B=new Conta("002", "voce");
		boolean ok=A.depositar(new BigDecimal("3000"));
		System.out.println("Deposito realizado: "+ok);
		ok=A.sacar(new BigDecimal("500"));
		ok=A.transferir(B, new BigDecimal("1000"));
		System.out.println("Transferencia realizada: "+ok);
		System.out.println(A.getSaldo());
		System.out.println(B.getSaldo());
		A.imprimirExtrato();
	}

}
