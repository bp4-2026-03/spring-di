package com.github.sanchezih.di.cb;

public class SpellChecker {

	/**
	 * Constructor por defecto.
	 * 
	 * 👉 Spring lo ejecuta cuando crea el bean.
	 * 👉 El println ayuda a ver el orden de creación en ejecución.
	 */
	public SpellChecker() {
		System.out.println("Inside SpellChecker constructor.");
	}

	/**
	 * Método de negocio.
	 * 
	 * 👉 Representa la funcionalidad que será utilizada por TextEditor.
	 */
	public void checkSpelling() {
		System.out.println("Inside checkSpelling.");
	}
}