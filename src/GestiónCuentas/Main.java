package GestiónCuentas;

import java.util.ArrayList;
import java.util.List;


public class Main {
	
	public static void main(String[] args) {
		
		
		
		CuentaBancaria juan = new CuentaBancaria("334123", "juan", 233);
		CuentaBancaria ana = new CuentaBancaria("666412", "ana", 1500);
		CuentaBancaria andres = new CuentaBancaria("975618", "andres", -5);
		CuentaBancaria maria = new CuentaBancaria("346781", "maria", 3460);
		
		
		List<CuentaBancaria> gestor	= new ArrayList<>();
		gestor.add(juan);
		gestor.add(ana);
		gestor.add(andres);
		gestor.add(maria);
		
		
		
		GestorCuentas gestorCuentas = new GestorCuentas(gestor);
		
		System.out.println(gestorCuentas.cuentaConMasSaldo());
		System.out.println(gestorCuentas.saldoTotal());
		System.out.println(gestorCuentas.cuentasConSaldoMayorDe(500));
		
		
	}

}
 