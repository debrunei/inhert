public class App {
    public static void main(String[] args) {
        Person teacher = new Teacher("bob", 45, "English");
        teacher.introduce();
        Person student = new Student("Jeff", 18, 31415926);
        student.introduce();
    }
}
