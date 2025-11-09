//Example of class and object in Java
class Student {
 // Fields (variables)
 String name;
 int rollNumber;
 int marks;

 // Method to display student info
 void displayInfo() {
     System.out.println("Student Name: " + name);
     System.out.println("Roll Number: " + rollNumber);
     System.out.println("Marks: " + marks);
 }
}

class Main {
 public static void main(String[] args) {
     // Object creation
     Student s1 = new Student();
     s1.name = "ganesh";
     s1.rollNumber = 101;
     s1.marks = 88;

     Student s2 = new Student();
     s2.name = "gnani";
     s2.rollNumber = 102;
     s2.marks = 92;

     // Displaying information
     s1.displayInfo();
     s2.displayInfo();
 }
}
