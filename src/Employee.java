public class Employee extends Human implements IWork, IStudy {
    private static int employeeCount = 0;
    private String job;
    private float salary;

    public Employee(int age, String name, boolean isFemale, String job, float salary) {
        super(age,name,isFemale);
        this.job = job;
        this.salary = salary;
        employeeCount++;
    }
    @Override
    public void greet() {
        System.out.println("I am an employee.");
    }
    @Override
    public void drinkCoffee() {
        System.out.println("Employee is drinking coffee.");
    }
    @Override
    public void work() {
        System.out.println("Employee is working.");
    }
    @Override
    public void sleep() {
        System.out.println("Employee is sleeping.");
    }
    @Override
    public void study() {
        System.out.println("Employee is studying.");
    }

    public float getSalary() {
        return salary;
    }
    public void setSalary(float salary) {
        this.salary = salary;
    }
    public String getJob() {
        return job;
    }
    public void setJob(String job) {
        this.job = job;
    }
    public static int getEmployeeCount() {
        return employeeCount;
    }
}
