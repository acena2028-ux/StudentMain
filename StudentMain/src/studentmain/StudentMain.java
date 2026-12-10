/*
 * Click nbfs://nbhost/SystemFileSystem/Templates/Licenses/license-default.txt to change this license
 * Click nbfs://nbhost/SystemFileSystem/Templates/Classes/Main.java to edit this template
 */
package studentmain;

/**
 *
 * @author acena2028
 */
//public class
public class StudentMain {

    public static void main(String args[]) {
        Student st1 = new Student("Bob", "Smith");
//doesn't do anything right now.
    }
}

//basic class Student - should have 3 courses

class Student {

    private String firstName, lastName;
    Course c1 = new Course();
    int s = c1.setScore(85);
    
//empty constructor to create empty Student object

    public Student() {
        firstName = "";
        lastName = "";
    }
    
//basic constructor to create Student object with name only

    public Student(String first, String last) {
        firstName = first;
        lastName = last;
    }
    
//needs a constructor to include 3 course objects
//basic toString code

    public String toString() {
        String result;
        result = firstName + " " + lastName + "\n";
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
}
