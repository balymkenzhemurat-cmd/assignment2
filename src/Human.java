public class Human {
    private int age;
    private String name;
    private boolean isFemale;

            public Human(int age, String name, boolean isFemale) {
                this.age = age;
                this.name = name;
                this.isFemale = isFemale;
        System.out.println("Human has been initialized with properties ");
            }
            public int getAge() {
                return age;
            }
            public void setAge(int age) {
                this.age = age;
            }
            public String getName() {
                return name;
            }
            public void setName(String name) {
                this.name = name;
            }
            public boolean isFemale() {
                return isFemale;
            }
            public void setFemale(boolean female) {
                this.isFemale = female;
            }
            public void greet() {
                System.out.println("Hi my name is " + name);
            }

}
