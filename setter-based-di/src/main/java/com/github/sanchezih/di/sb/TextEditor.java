package com.github.sanchezih.di.sb;

public class TextEditor {

	private SpellChecker spellChecker; // Dependencia (puede ser null si no se inyecta)

	/**
	 * Metodo setter para inyectar la dependencia.
	 * 
	 * Spring va a llamar automáticamente a este método después de crear el objeto.
	 * 
	 * Es equivalente a hacer: TextEditor te = new TextEditor();
	 * te.setSpellChecker(spellChecker);
	 * 
	 * A diferencia del constructor, el objeto puede existir sin esta dependencia
	 * (estado incompleto).
	 */
	public void setSpellChecker(SpellChecker spellChecker) {
		System.out.println("Inside setSpellChecker.");
		this.spellChecker = spellChecker;
	}

	/**
	 * Getter de la dependencia.
	 * 
	 * No es obligatorio para la inyeccion, pero puede ser util para testing o
	 * inspeccion del estado del objeto.
	 */
	public SpellChecker getSpellChecker() {
		return spellChecker;
	}

	/**
	 * Metodo de negocio.
	 * 
	 * Usa la dependencia inyectada para ejecutar su logica.
	 * 
	 * Si el setter nunca fue llamado, esto podria lanzar un NullPointerException.
	 */
	public void spellCheck() {
		spellChecker.checkSpelling();
	}
}