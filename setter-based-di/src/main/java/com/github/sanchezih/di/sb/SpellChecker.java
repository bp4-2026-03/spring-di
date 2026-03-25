package com.github.sanchezih.di.sb;

public class SpellChecker {

	/**
	 * Constructor por defecto.
	 * 
	 * Spring lo ejecuta al crear el bean. Sirve para visualizar cuando se instancia
	 * el objeto.
	 */
	public SpellChecker() {
		System.out.println("Inside SpellChecker constructor.");
	}

	/**
	 * Metodo de negocio.
	 * 
	 * Funcionalidad que sera utilizada por TextEditor.
	 */
	public void checkSpelling() {
		System.out.println("Inside checkSpelling.");
	}
}