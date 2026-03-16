package com.utad.calculadora;

import static org.junit.Assert.*;

import java.util.Arrays;
import java.util.Collection;

import org.junit.Test;
import org.junit.runner.RunWith;
import org.junit.runners.Parameterized;
import org.junit.runners.Parameterized.Parameters;

@RunWith(Parameterized.class)
public class CalculadoraTest {
	private int nume1, nume2, result;
	
	

	public CalculadoraTest(int nume1, int nume2, int result) {
		super();
		this.nume1 = nume1;
		this.nume2 = nume2;
		this.result = result;
	}
	
	@Test
	public void testSumar() {
		Calculadora calculadora = new Calculadora(nume1, nume2);
		int resultado= calculadora.sumar();
		assertEquals("El resultado de la suma no es correcto", result, resultado);
	}

	@Parameters
	public static Collection<Object[]> numeros(){
		return Arrays.asList(new Object[][] {{5,5,10},
											{23, 21, 44},
											{1,2,3}});
	}
}
