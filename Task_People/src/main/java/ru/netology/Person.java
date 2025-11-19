package ru.netology;

import java.util.Objects;

public class Person {
    protected final String name;
    protected final String surname;
    protected int age;
    protected String currentCity;

    protected boolean hasAge;

    public Person(String name, String surname, int age, String currentCity, boolean hasAge) {
        if (name == null || name.isEmpty() || surname == null || surname.isEmpty()) {
            throw new IllegalStateException("Недостоверные данные, проверьте имя и фамилию");
        }
        if (age < 0 || age > 200) {
            throw new IllegalArgumentException("Некорректный возраст");
        }
        this.name = name;
        this.surname = surname;
        this.age = age;
        this.hasAge = hasAge;
        this.currentCity = currentCity;
    }

    public void happyBirthday() {
        if (hasAge()) {
            age++;
        }
    }

    public void setAddress(String city) {
        this.currentCity = city;
    }

    public boolean hasAddress() {
        return currentCity != null;
    }

    public String getCurrentCity() {
        return currentCity;
    }

    public String getName() {
        return name;
    }

    public String getSurname() {
        return surname;
    }

    public int getAge() {
        return age;
    }

    public boolean hasAge() {
        return hasAge;
    }

    public PersonBuilder newChildBuilder() {
        PersonBuilder personBuilder = new PersonBuilder();
        personBuilder.setSurname(this.surname);
        personBuilder.setAddress(this.currentCity);
        return personBuilder;
    }

    @Override
    public String toString() {
        return "Person{" +
                "name='" + name + '\'' +
                ", surname='" + surname + '\'' +
                ", age=" + age +
                ", CurrentCity='" + currentCity + '\'' +
                '}';
    }

    @Override
    public int hashCode() {
        return Objects.hash(name, surname, age, currentCity, hasAge);
    }
}

