class Student {

    String name;
    int rollNumber;
    String address;

    Student(String name, int rollNumber, String address) {
        this.name = name;
        this.rollNumber = rollNumber;
        this.address = address;
    }

    void display() {
        System.out.println("Name: " + name + ", Roll: " + rollNumber + ", Address: " + address);
    }
}

public class Main {
    public static void main(String[] args) {
        Student s1 = new Student("Alice", 101, "123 Maple St");
        s1.display();
    }
}
