package com.github.wesleyegberto.model;

public class Warrior {
	@SuppressWarnings("unused")
	private Person person;
	private String type;

	public Warrior(Person person) {
		this.person = person;
		type = "Warrior " + person.getAge();
	}

	public String getType() {
		return type;
	}

	public String toString() {
		return type;
	}

}