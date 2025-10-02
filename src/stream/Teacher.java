package stream;

public class Teacher {
    String name;
    int age;
    int salary;
    public Teacher(String name, int age, int salary) {
        this.name = name;
        this.age = age;
        this.salary = salary;
    }
    @Override
    public String toString() {
        return "Teacher{name='" + name + "', age=" + age + "}";
    }


}
