package com.github.sanchezih.di.cb;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {

		//
		// Se inicializa el contenedor de Spring leyendo el XML.
		// 👉 A partir de este momento, Spring se encarga de crear
		// y conectar todos los beans definidos.
		//
		ApplicationContext context = new ClassPathXmlApplicationContext("applicationcontext.xml");

		//
		// Se solicita el bean "textEditor" al contenedor.
		// 👉 No lo creamos nosotros con new, lo gestiona Spring.
		//
		TextEditor te = (TextEditor) context.getBean("textEditor");

		//
		// Se utiliza el objeto normalmente.
		// 👉 Internamente ya tiene su dependencia inyectada.
		//
		te.spellCheck();
	}
}