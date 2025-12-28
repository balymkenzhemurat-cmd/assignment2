public final class Student extends Human implements IStudy {
    private String id;
    private float gpa;
    private String lastName;
    public Student(int age, String name, boolean isFemale, String id, float gpa, String lastName) {
        super(age, name, isFemale);
        this.id = id;
        this.gpa = gpa;
        this.lastName = name;

    }
    @Override
    public void greet() {
        System.out.println("I am a student.");
    }
    @Override
    public void sleep() {
        System.out.println("Student is sleeping.");
    }
    @Override
    public void study() {
        System.out.println("Student is studying.");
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
