package com.exp.accessModifierPkg1;

import com.exp.accessModifierPkg2.*;
public class A {

	public static void main(String[] args) {
		C c = new C();
		System.out.println(c.publicMessage);
	}

}
