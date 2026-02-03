package examen.g63589.library.model;

public class Person {
    private String fullName;
    private Country nationality;

    public Person(String fullName, Country nationality) {
        this.fullName = fullName;
        this.nationality = nationality;
    }

    public String getFullName() {
        return fullName;
    }

    @Override
    public String toString() {
        return "Person{" +
                "fullName='" + fullName + '\'' +
                ", nationality=" + nationality +
                '}';
    }

    public Country getNationality() {
        return nationality;
    }
}
