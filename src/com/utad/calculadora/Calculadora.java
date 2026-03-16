package com.utad.calculadora;

public class Calculadora {

	private int num1, num2;
	
	public Calculadora(int n1, int n2) {
		this.num1= n1;
		this.num2= n2;
	}
	
	public int sumar() {
		return this.num1+this.num2;
	}
}
