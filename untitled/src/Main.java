import java.util.Objects;

class Person {
    String version = "Person";
}
class Student extends Person {
    String version = super.version;

    @Override
    public boolean equals(Object o) {
        if (o == null || getClass() != o.getClass()) return false;
        Student student = (Student) o;
        return Objects.equals(version, student.version);
    }

    @Override
    public int hashCode() {
        return Objects.hashCode(version);
    }
}
public class Main {
    public static void main(String[] args) {
        Student person = new Student ();
        System.out.println(person.version);
    }
}