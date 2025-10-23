public class Student extends Person {

    protected int grade_level;

    public Student(String name, int age, int grade_level) {
        super(name, age);
        this.grade_level = grade_level;
    }

    @Override
    public void introduce() {
        System.out.println("The student name is " + name +
                " The student age is " + age +
                " The student's grade level is " + grade_level);
    }
}
