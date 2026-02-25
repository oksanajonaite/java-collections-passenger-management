package Practice_SetMap.StudentGradesRegistry2;

import java.util.*;

public class Main {
    public static void main(String[] args) {

        //
        //Student Grades Registry You receive the following grade records:
        // ("Alice", "Math", 5)
        // ("Alice", "Math", 4)
        // ("Alice", "Physics", 3)
        // ("Bob", "Math", 2)
        // ("Bob", "Chemistry", 5)
        // ("Bob", "Chemistry", 5)
        // ("Clara", "Math", 5)
        // Tasks:
        // Organize the data as: Student → Subject → Set of grades For each student,
        // list all subjects they study.
        // Show the highest grade for each subject of each student.

        //String - student
        //Map<String, Set<Integer>> - subject and set of grades

        // records with all data
        List<Record> records = List.of(
                new Record("Alice", "Math", 5),
                new Record("Alice", "Math", 4),
                new Record("Alice", "Physics", 3),
                new Record("Bob", "Math", 2),
                new Record("Bob", "Chemistry", 5),
                new Record("Bob", "Chemistry", 5),
                new Record("Clara", "Math", 5)
        );

        //Student → Subject → Set of grades

        Map<String, Map<String, Set<Integer>>> registry = new HashMap<>();

        //uzpildome registry
        for (Record record : records) {
            //jei studentas nerastas - pridedame
            registry.putIfAbsent(record.student, new HashMap<>());
            //gauname studento map
            Map<String, Set<Integer>> subjectMap = registry.get(record.student);
            //jei dalykas nerastas - pridedame tuscia Set
            subjectMap.putIfAbsent(record.subject, new HashSet<>());
            //pridedame pazymi
            subjectMap.get(record.subject).add(record.grade);
        }

        //isvedame visus studentus ir ju dalykus
        System.out.println("Subject per student:");
        for (String student : registry.keySet()) {
            System.out.println(student + " studies: " + registry.get(student).keySet());
        }

        //auksciausias pazymis
        System.out.println("\nHighest grades: ");
        for (String student : registry.keySet()) {
            System.out.println("\nStudent: " + student);

            Map<String, Set<Integer>> subjects = registry.get(student);

            for (String subject : subjects.keySet()) {
                Set<Integer> grades = subjects.get(subject);

                int maxGrade = Collections.max(grades);

                System.out.println("  " + subject + " → highest: " + maxGrade);
            }
        }
    }

}


class Record {
    String student;
    String subject;
    int grade;

    public Record(String student, String subject, int grade) {
        this.student = student;
        this.subject = subject;
        this.grade = grade;
    }
}

