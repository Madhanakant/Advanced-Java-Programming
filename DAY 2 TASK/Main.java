class Student {
    // Data members
    private int id = 101;
    String name = "Madhanakant";  // Default
    public int age = 20;

    // Methods
    private void displayId() {
        System.out.println("ID: " + id);
    }

    void displayName() {
        System.out.println("Name: " + name);
    }
    public void showId(){
        displayId();
    }
    public void displayAge() {
        System.out.println("Age: " + age);
    }
}

class Main {
    public static void main(String[] args) {

        Student s = new Student();

       // Accessing data members
         System.out.println(s.id); // Error: private
        System.out.println("Name: " + s.name);
        System.out.println("Age: " + s.age);

        // Accessing methods
         s.showId(); // Error: private
        s.displayName();
        s.displayAge();
    }
}
