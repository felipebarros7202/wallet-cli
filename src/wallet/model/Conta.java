package wallet.model;

import java.math.BigDecimal;
import java.util.ArrayList;
import java.util.Collections;
import java.util.List;
import java.math.RoundingMode;

public class Conta {
	private String numero;
	private String titular;
	private BigDecimal saldo;
	private List<Transacao> extrato;
	
	public Conta(String numero, String titular) {
		this.numero=numero;
		this.titular=titular;
		this.saldo=BigDecimal.ZERO;
		this.extrato=new ArrayList<>();
	}
	
	public String getNumero() {
		return numero;
	}
	public String getTitular() {
		return titular;
	}
	public BigDecimal getSaldo() {
		return saldo;
	}
	public List<Transacao> getExtrato(){
		return Collections.unmodifiableList(extrato);
	}
	public boolean depositar(BigDecimal valor) {
		String descricao="Deposito";
		if(valor==null || valor.compareTo(BigDecimal.ZERO)<=0) {
			return false;
		}
		this.saldo=this.saldo.add(valor);
		this.extrato.add(new Transacao(TipoTransacao.DEPOSITO, valor, descricao));
		return true;
	}
	public boolean sacar(BigDecimal valor) {
		String descricao="Saque";
		if(valor==null || valor.compareTo(BigDecimal.ZERO)<=0 || valor.compareTo(this.saldo) > 0 || valor.compareTo(BigDecimal.valueOf(1000)) >0) {
			return false;
		}
		BigDecimal temp=this.saldo.subtract(valor);
		if(temp.compareTo(BigDecimal.valueOf(2))<=0) return false;
		if(valor.compareTo(BigDecimal.valueOf(500))>0) {
			this.saldo=this.saldo.subtract(BigDecimal.valueOf(2));
			String descricaoPagante="Taxa no valor de 2 reais em saques acima de R$500,00";
			this.extrato.add(new Transacao(TipoTransacao.TAXA, BigDecimal.valueOf(2), descricaoPagante));
		}
		
		this.saldo=this.saldo.subtract(valor);
		this.extrato.add(new Transacao(TipoTransacao.SAQUE, valor, descricao));
		return true;
	}
	private boolean sacarTransferencia(BigDecimal valor) {
		if(valor==null || valor.compareTo(BigDecimal.ZERO)<=0 || valor.compareTo(this.saldo) > 0) {
			return false;
		}
		BigDecimal taxa=BigDecimal.valueOf(0);
		if(valor.compareTo(BigDecimal.valueOf(1000))>0) {
			taxa=valor.multiply(BigDecimal.valueOf(0.01));
			taxa=taxa.setScale(2, RoundingMode.HALF_UP);
		}
		
		BigDecimal temp=this.saldo.subtract(valor.add(taxa));
		if(temp.compareTo(BigDecimal.ZERO)<0) return false;
		if(taxa.compareTo(BigDecimal.ZERO)>0) {
			String descricaoPagante="Taxa no valor de 1% da transação em valores acima de R$1000,00";
			this.extrato.add(new Transacao(TipoTransacao.TAXA, taxa, descricaoPagante));
		}
		this.saldo=this.saldo.subtract(valor.add(taxa));
		return true;
	}
	public boolean transferir(Conta destino, BigDecimal valor) {
		boolean saque;
		if(valor==null || valor.compareTo(BigDecimal.ZERO)<=0 || valor.compareTo(BigDecimal.valueOf(5000))>0) {
			return false;
		}
		if(destino==null || destino.numero.equals(this.numero)) {
			return false;
		}
		saque=(sacarTransferencia(valor));
		if(saque==true) {
				String descricaoRecebedor="Transferencia recebida.";
				String descricaoPagante="Transferencia enviada com sucesso.";
				destino.saldo=destino.saldo.add(valor);
				destino.extrato.add(new Transacao(TipoTransacao.TRANSFERENCIA_RECEBIDA, valor, descricaoRecebedor));
				this.extrato.add(new Transacao(TipoTransacao.TRANSFERENCIA_ENVIADA, valor, descricaoPagante));
				return true;
		}
		else return false;
	}
	public void imprimirExtrato() {
		if(this.extrato.isEmpty()) {
			System.out.println("Extrato vazio.\n");
			return;
		}
		for(Transacao t : extrato) {
			System.out.println(t);
		}
	}
}
