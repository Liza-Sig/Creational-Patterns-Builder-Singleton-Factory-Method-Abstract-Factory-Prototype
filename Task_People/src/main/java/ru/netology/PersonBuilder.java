package ru.netology;

public class PersonBuilder {
    protected String name;
    protected String surname;
    protected int age;
    protected String currentCity;
    protected boolean hasAge;

    public PersonBuilder setName(String name) {
        this.name = name;
        return this;
    }

    public PersonBuilder setSurname(String surname) {
        this.surname = surname;
        return this;
    }

    public PersonBuilder setAge(int age) {
        if (age < 0 || age > 200) {
            throw new IllegalArgumentException("Некорректный возраст (от 0 до 200 лет)");
        }
        this.age = age;
        this.hasAge = true;
        return this;
    }

    public PersonBuilder setAddress(String city) {
        this.currentCity = city;
        return this;
    }

    public Person build() {
        if (name == null || name.isEmpty() || surname == null || surname.isEmpty()) {
            throw new IllegalStateException("Недостоверные данные, проверьте имя и фамилию");
        }
        if (age < 0 || age > 200) {
            throw new IllegalArgumentException("Некорректный возраст");
        }
        return new Person(name, surname, age, currentCity, hasAge);
    }
}
