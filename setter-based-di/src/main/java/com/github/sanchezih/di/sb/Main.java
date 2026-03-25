package com.github.sanchezih.di.sb;

import org.springframework.context.ApplicationContext;
import org.springframework.context.support.ClassPathXmlApplicationContext;

public class Main {

	public static void main(String[] args) {

		// Se inicializa el contenedor de Spring leyendo el XML.
		ApplicationContext context = new ClassPathXmlApplicationContext("applicationcontext.xml");

		// Se obtiene el bean "textEditor" desde el contenedor. Ya fue creado y
		// configurado por Spring.
		TextEditor textEditor = (TextEditor) context.getBean("textEditor");

		// Se utiliza el objeto normalmente. En este punto, la dependencia ya fue
		// inyectada vía setter.

		textEditor.spellCheck();
	}
}