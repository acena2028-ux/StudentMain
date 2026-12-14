/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentmain;
import java.util.ArrayList;
import java.util.Scanner;

/**
 *
 * @author acena2028
 */
//public class
public class StudentMain {

    public static void main(String args[]) {
        // create new Scanner object
        Scanner scan = new Scanner(System.in);
        // create new Program
        Program program = new Program();
        
        // initialize running variable as true
        boolean running = true;
        // initialize option variable as "a" for add Student
        int option = 1;
        
        
        // while loop keeps the program running while running = true
        while (running == true) {
            // Add a new Student:
            if (option == 1) {
                System.out.println("Name of new student: ");
                // assign User input to String and add new Student
                String nameIn = scan.nextLine();
                program.addStudent(nameIn);
                option = program.nextChoice(scan);
                
            // Update a Student's scores:
            } else if (option == 2) {
                System.out.println("Which student? (please type the student's corresponding number)");
                System.out.print(program.allStudents());
                int studentNum = scan.nextInt();
                scan.nextLine();
                program.updateStudentScores(studentNum, scan);
                option = program.nextChoice(scan);
                
            // View a Student's scores:
            } else if (option == 3) {
                System.out.println("Which student? (please type the student's corresponding number)");
                System.out.print(program.allStudents());
                int studentNum = scan.nextInt();
                scan.nextLine();
                System.out.println(program.viewStudent(studentNum));
                option = program.nextChoice(scan);
                
            // See all Students:
            } else if (option == 4) {
                System.out.println("\nStudents:");
                System.out.print(program.allStudents());
                option = program.nextChoice(scan);
                
            // Quit program:
            } else if (option == 5) {
                System.out.println("\nThank you! Program ended.");
                running = false;
                
            // ask for new option input:
            } else {
                System.out.println("Invalid option. Please enter a number from 1 to 5.");
                option = program.nextChoice(scan);
            }
        }
    }
}

//basic class Student - should have 3 courses

class Student {

    private String name;
    private double average = 0;
    // initialize empty ArrayList to eventually hold courses
    ArrayList<Course> courses = new ArrayList<>();
    
    // empty constructor to create empty Student object
    // creates 3 new course objects in ArrayList
    public Student() {
        name = "";
        for (int i = 0; i < 3; i++) {
            Course c = new Course();
            courses.add(c);
        }
    }
    
    //constructor to create Student object with name and course objects
    public Student(String nameP) {
        name = nameP;
        for (int i = 0; i < 3; i++) {
            Course c = new Course();
            courses.add(c);
        }
    }
    
    // method to calculate the average of all a student's scores
    public void averageScore() {
        int total = 0;
        final double NUM = 3.0;
        for (int i = 0; i < courses.size(); i++) {
            total += (courses.get(i)).getScore();
        }
        average = total / NUM;
    }
    
    // method to create a String containing test scores in a list
    private String getList() {
        String list = "";
        for (int i = 0; i < courses.size(); i++) {
            list += (i + 1) + ": " + courses.get(i);
        }
        return list;
    }
    
    // method to update the scores of a student
    public void updateScores(Scanner scan) {
        for (int i = 0; i < courses.size(); i++) {
            System.out.println("Enter score for Course " + (i + 1) + ": ");
            int newScore = scan.nextInt();
            scan.nextLine();
            courses.get(i).setScore(newScore);
        }
        // Recalculate average after updating scores
        this.averageScore();
    }
    
    // access name value
    public String getName() {
        return name;
    }
    
    
    private String getCourseList() {
        String list = "";
        for (int i = 0; i < courses.size(); i++) {
            list += "Course " + (i + 1) + ": " + courses.get(i) + "\n";
        }
        return list;
    }
    
    //basic toString code
    public String toString() {
        String result = name + "\nAverage Score: " + average 
        + "\n" + this.getCourseList();
        return result;
    }
}


//basic class Course

class Course {

    public int score = 0;

    public int setScore(int inScore) {
        score = inScore;
        return score;
    }

    public int getScore() {
        return score;
    }
    
    // override toString method
    @Override
    public String toString() {
        return String.valueOf(score);
    }
}


// class to run the program
class Program {
    // create empty ArrayList to eventually hold Student objects
    ArrayList<Student> students = new ArrayList<>();
    
    // method to add a student to students list
    public void addStudent(String nameP) {
        // instantiate new Student object with String name
        Student s = new Student(nameP);
        students.add(s);
    }
    
    // method to view a single student
    // implments the toString override for Student objects
    public String viewStudent(int studentNum) {
        int index = studentNum - 1;
        if (index >= 0 && index < students.size()) {
            return "\n" + students.get(index).toString();
        } else {
            return "Invalid student number.";
        }
    }
    
    // method to see all students in a numbered list
    public String allStudents() {
        String list = "";
        for (int i = 0; i < students.size(); i++) {
            list += (i + 1) + ": " + students.get(i).getName() + "\n";
        }
        return list;
    }
    
    // method to ask for next User choice
    // runs after each option is executed
    public int nextChoice(Scanner scan) {
        System.out.println(this);
        // Check if the user actually typed an integer
        if (scan.hasNextInt()) {
            int choice = scan.nextInt();
            scan.nextLine();
            return choice;
        } else {
            scan.nextLine();
            return -1;
        }
    }
    
    // method to properly implement updateScores in main method
    public void updateStudentScores(int studentNum, Scanner scan) {
        int i = studentNum - 1;
        if (i >= 0 && i < students.size()) {
            students.get(i).updateScores(scan);
            System.out.println("Scores updated!");
        } else {
            System.out.println("Invalid student number.");
        }
    }
    
    // toString method prints list of options a User can choose
    @Override
    public String toString() {
        String message = "\nWhat next? (please type the option's corresponding number)\n1: Add a new student\n2: Update a student's scores\n" 
        + "3: View a student's scores\n4: See all students\n5: Quit program";
        return message;
    }
}
