package Practice_SetMap.StudentGradesRegistry;

import java.util.ArrayList;
import java.util.List;

public class Main {
    //Task 3 — Student Grades Registry
//You receive the following grade records:
//
//("Alice", "Math", 5)
//("Alice", "Math", 4)
//("Alice", "Physics", 3)
//("Bob", "Math", 2)
//("Bob", "Chemistry", 5)
//("Bob", "Chemistry", 5)
//("Clara", "Math", 5)
//Tasks:
//Organize the data as:
// Student → Subject → Set of grades
//For each student, list all subjects they study.
//Show the highest grade for each subject of each student.
    public static void main(String[] args) {

        List<Student> students = new ArrayList<>();

        List<Subject> aliceSubjectList = new ArrayList<>();
        Subject aliceMath = new Subject(List.of(5, 4), "Math");
        Subject alicePhysics = new Subject(List.of(3), "Physics");

        aliceSubjectList.add(aliceMath);
        aliceSubjectList.add(alicePhysics);

        Student alice = new Student();
        alice.setSubjects(aliceSubjectList);
        alice.setName("Alice");

        students.add(alice);
        System.out.println(alice);

        List<Subject> bobSubjectList = new ArrayList<>();
        Subject bobMath = new Subject(List.of(2), "Math");
        Subject bobChemistry = new Subject(List.of(5, 5), "Chemistry");

        bobSubjectList.add(bobMath);
        bobSubjectList.add(bobChemistry);

        Student bob = new Student();
        bob.setSubjects(bobSubjectList);
        bob.setName("Bob");

        students.add(bob);
        System.out.println(bob);

        List<Subject> claraSubjectList = new ArrayList<>();
        Subject claraMath = new Subject(List.of(5), "Math");

        claraSubjectList.add(claraMath);
        Student clara = new Student();
        clara.setSubjects(claraSubjectList);
        clara.setName("Clara");
        System.out.println(clara);

        System.out.println(students);
    }
}

