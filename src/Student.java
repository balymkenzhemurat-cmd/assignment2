public class Student extends Human {
    private String id;
    private float gpa;
    public Student(int age, String name, boolean isFemale, String id, float gpa) {
        super(age, name, isFemale);
        this.id = id;
        this.gpa = gpa;

    }
    @Override
    public void greet() {
        System.out.println("I am a student.");
    }
    public  String getId() {
        return id;
    }
    public void setId(String id) {
        this.id = id;
    }
    public float getGpa() {
        return gpa;
    }
    public void setGpa(float gpa) {
        this.gpa = gpa;
    }
}
