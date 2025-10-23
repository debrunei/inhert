public class Teacher extends Person {

    private final String subject;

    public Teacher(String name, int age, String subject) {
        super(name, age);
        this.subject = subject;
    }

    @Override
    public void introduce() {
        System.out.println("The teacher's name is " + name +
                " The teacher's age is " + age +
                " The teacher's subject is " + subject);
    }
}
