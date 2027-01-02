package wallet.model;

import java.math.BigDecimal;
import java.time.LocalDateTime;

public class Transacao {
	private TipoTransacao tipo;
	private BigDecimal valor;
	private String descricao;
	private LocalDateTime dataHora;
	
	public Transacao(TipoTransacao tipo, BigDecimal valor, String descricao){
		this.tipo=tipo;
		this.valor=valor;
		this.descricao=descricao;
		this.dataHora=LocalDateTime.now();
	}
	
	public TipoTransacao getTipo(){
		return tipo;
	}
	public BigDecimal getValor() {
		return valor;
	}
	public String getDescricao() {
		return descricao;
	}
	public LocalDateTime getDataHora() {
		return dataHora;
	}
	@Override
	public String toString() {
		return "\nTipo de transacao: "+getTipo()+"\nValor da transacao: R$"+getValor()+"\nDescricao: "+getDescricao()+"\nData e hora: "+getDataHora();
	}
}