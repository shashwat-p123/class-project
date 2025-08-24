// // Experiment 1: Implementing Parameterized Constructor
// class Book {
//     String title;
//     String author;
//     double price;
//     public Book(String title, String author, double price) {
//         this.title = title;
//         this.author = author;
//         if (price > 0) {
//             this.price = price;
//         } else {
//             this.price = 0.0; 
//         }
//     }
//     public void displayDetails() {
//         System.out.println("Title: " + title + ", Author: " + author + ", Price: " + price);
//     }
// }
// public class classmain {
//     public static void main(String[] args) {
//         Book book1 = new Book("Java Programming", "James Gosling", 599.0);
//         book1.displayDetails();
//     }
// }

// Experiment 2: Constructor Overloading
// class Rectangle {
//     double length;
//     double breadth;
//     public Rectangle() {
//         this.length = 1.0;  
//         this.breadth = 1.0;  
//     }
//     public Rectangle(double length, double breadth) {
//         if (length > 0 && breadth > 0) {
//             this.length = length;
//             this.breadth = breadth;
//         } else {
//             this.length = 1.0;   
//             this.breadth = 1.0;
//         }
//     }
//     public double calculateArea() {
//         return length * breadth;
//     }
//     public void displayArea() {
//         System.out.println("Area: " + calculateArea());
//     }
// }
// public class classmain {
//     public static void main(String[] args) {
//         Rectangle rect1 = new Rectangle();
//         rect1.displayArea();
//         Rectangle rect2 = new Rectangle(5, 3);
//         rect2.displayArea();
//     }
// }



// Experiment 3: Using this Keyword
// class Student {
//     String name;
//     double marks;

//     public Student(String name, double marks) {
//         this.name = name;
//         if (marks >= 0 && marks <= 100) {
//             this.marks = marks;
//         } else {
//             this.marks = 0.0; 
//         }
//     }

//     public void displayInfo() {
//         System.out.println("Name: " + this.name + ", Marks: " + this.marks);
//     }
// }

// public class thisword {
//     public static void main(String[] args) {
//         Student s1 = new Student("Shashwat", 80); 
//         s1.displayInfo();
//     }
// }


// Experiment 4: Method Overloading
// class MathOperations {
//     public int add(int a, int b) {
//         return a + b;
//     }
//     public double add(double a, double b) {
//         return a + b;
//     }
// }
// public class MethodOverloading {
//     public static void main(String[] args) {
//         MathOperations math = new MathOperations();
//         int sum1 = math.add(5, 3);          
//         double sum2 = math.add(4.5, 6.5);   
//         System.out.println(sum1);
//         System.out.println(sum2);
//     }
// }

// Experiment 5: Encapsulation
// class BankAccount {
//     private String accountNumber;
//     private double balance;
//     public BankAccount(String accountNumber, double balance) {
//         this.accountNumber = accountNumber;
//         if (balance >= 0) {
//             this.balance = balance;
//         } else {
//             this.balance = 0.0; 
//         }
//     }
//     public String getAccountNumber() {
//         return accountNumber;
//     }
//     public double getBalance() {
//         return balance;
//     }
//     public void setBalance(double balance) {
//         if (balance >= 0) {
//             this.balance = balance;
//         } else {
//             System.out.println("Balance cannot be negative!");
//         }
//     }
//     public void displayAccount() {
//         System.out.println("Account: " + accountNumber + ", Balance: " + balance);
//     }
// }
// public class ba {
//     public static void main(String[] args) {
//         BankAccount account1 = new BankAccount("AC12345", 1000);
//         account1.displayAccount();
//     }
// }

// Experiment 1 – Basic Input/Output in Java
// import java.util.Scanner;

// public class ba {
//     public static void displayUserInfo(String name, int age) {
//         System.out.println("Hello " + name + ", you are " + age + " years old.");
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         String name = sc.nextLine();
//         int age = sc.nextInt();
//         if (age >= 1 && age <= 120 && name.length() <= 50) {
//             displayUserInfo(name, age);
//         } else {
//             System.out.println("Invalid input!");
//         }
//         sc.close();
//     }
// }

// Experiment 2 – Simple Calculator (Addition, Subtraction, Multiplication, Division)
// import java.util.Scanner;

// public class jh {
//     public static void performOperations(int a, int b) {
//         System.out.println("Sum: " + (a + b));
//         System.out.println("Difference: " + (a - b));
//         System.out.println("Product: " + (a * b));
//         if (b != 0) {
//             System.out.println("Quotient: " + (a / b));
//         } else {
//             System.out.println("Quotient: Division by zero is not allowed.");
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         performOperations(a, b);
//         sc.close();
//     }
// }

// Experiment 3 – Even or Odd
// import java.util.Scanner;
// public class dt {
//     public static String checkEvenOdd(int n) {
//         if (n % 2 == 0) {
//             return "Even";
//         } else {
//             return "Odd";
//         }
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int n = sc.nextInt();
//         System.out.println(checkEvenOdd(n));
//         sc.close();
//     }
// }

// Experiment 4 – Find the Largest of Three Numbers
// import java.util.Scanner;
// public class jj {
//     public static int findLargest(int a, int b, int c) {
//         return Math.max(a, Math.max(b, c));
//         /*
//         if (a >= b && a >= c) {
//             return a;
//         } else if (b >= a && b >= c) {
//             return b;
//         } else {
//             return c;
//         }
//         */
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int a = sc.nextInt();
//         int b = sc.nextInt();
//         int c = sc.nextInt();
//         System.out.println(findLargest(a, b, c));
//         sc.close();
//     }
// }


// Experiment 5 – Grade Calculator
// import java.util.Scanner;
// public class ss {
//     public static void calculateGrade(int[] marks) {
//         int total = 0;
//         for (int m : marks) {
//             total += m;
//         }
//         double average = total / (double) marks.length;
//         char grade;
//         if (average >= 90) {
//             grade = 'A';
//         } else if (average >= 75) {
//             grade = 'B';
//         } else if (average >= 60) {
//             grade = 'C';
//         } else if (average >= 40) {
//             grade = 'D';
//         } else {
//             grade = 'F';  
//         }
//         System.out.println("Total: " + total);
//         System.out.println("Average: " + (int)average);
//         System.out.println("Grade: " + grade);
//     }
//     public static void main(String[] args) {
//         Scanner sc = new Scanner(System.in);
//         int[] marks = new int[5];
//         for (int i = 0; i < 5; i++) {
//             marks[i] = sc.nextInt();
//         }
//         calculateGrade(marks);

//         sc.close();
//     }
// }
