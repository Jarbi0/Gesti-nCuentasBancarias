package GestiónCuentas;

public class CuentaBancaria {
	private String numeroCuenta;
	private String titular;
	private double saldo;
	
	public CuentaBancaria(String numeroCuenta, String titular, double saldo) {
		setNumeroCuenta(numeroCuenta);
		setTitular(titular);
		setSaldo(saldo);
	}

	public String getNumeroCuenta() {
		return numeroCuenta;
	}
	public void setNumeroCuenta(String numeroCuenta) {
		this.numeroCuenta = numeroCuenta;
	}

	public String getTitular() {
		return titular;
	}
	public void setTitular(String titular) {
		this.titular = titular;
	}
	
	public double getSaldo() {
		return saldo;
	}
	public void setSaldo(double saldo) {
		if(saldo > 0) {
			this.saldo = saldo;
		}else this.saldo = 0.0;
		
	}
	
	
	public void depositar(double cantidad) {
		if (cantidad > 0) {
			saldo += cantidad;
		}
	}
	
	public void retirar(double cantidad) {
		if (cantidad > 0 && saldo >= cantidad) {
			saldo -= cantidad;
		}
	}
	
	
	@Override
	public String toString() {
		return numeroCuenta +" - Titular de la cuenta: " + titular + " | Saldo: " + saldo;
	}
	
	

}
