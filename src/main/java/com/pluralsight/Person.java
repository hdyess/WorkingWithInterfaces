package com.pluralsight;

public class Person implements Comparable<Person>{

	int age;
	String firstName;
	String lastName;

	public Person(String firstName, String lastName, int age) {
		this.firstName = firstName;
		this.lastName = lastName;
		this.age = age;
	}


	/*@Override
	public int compareTo(Person p) {
		return Integer.compare(this.age, p.age);
	}*/

	@Override
	public int compareTo(Person p) {
		if (this.lastName.equalsIgnoreCase(p.firstName)) {
			return this.firstName.compareTo(p.firstName);
		}
		return this.lastName.compareTo(p.lastName);
	}

	@Override
	public String toString() {
		return this.firstName + " " + this.lastName + ", " + this.age;
	}



}
