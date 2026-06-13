package GestiónCuentas;

import java.util.Comparator;
import java.util.List;

public class GestorCuentas {
	
	List<CuentaBancaria> gestor;
	
	public GestorCuentas(List<CuentaBancaria> gestor) {
	    this.gestor = gestor;
	}


	public CuentaBancaria cuentaConMasSaldo() {
		return gestor.stream()
					.max(Comparator.comparingDouble(s -> s.getSaldo()))
					.orElse(null);
	}
	
	
	public double saldoTotal() {
		return gestor.stream()
					.mapToDouble(a -> a.getSaldo())
					.sum();
	}
	
	
	public List<CuentaBancaria> cuentasConSaldoMayorDe(double cantidad) {
		return gestor.stream()
					.filter(a-> a.getSaldo()> cantidad)
					.toList();
	}
	
	

	
	
	
	

}
