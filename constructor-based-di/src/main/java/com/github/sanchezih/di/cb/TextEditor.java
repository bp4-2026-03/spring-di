package com.github.sanchezih.di.cb;

public class TextEditor {

	private SpellChecker spellChecker; // Dependencia que necesita para funcionar

	/**
	 * Constructor con inyección de dependencia.
	 * 
	 * 👉 En lugar de crear el SpellChecker dentro de la clase,
	 * lo recibe desde afuera (lo provee Spring).
	 * 
	 * 👉 Esto desacopla las clases y facilita testing y mantenimiento.
	 */
	public TextEditor(SpellChecker spellChecker) {
		System.out.println("Inside TextEditor constructor.");
		this.spellChecker = spellChecker;
	}

	/**
	 * Método de negocio.
	 * 
	 * 👉 Delega la funcionalidad en la dependencia SpellChecker.
	 */
	public void spellCheck() {
		spellChecker.checkSpelling();
	}
}