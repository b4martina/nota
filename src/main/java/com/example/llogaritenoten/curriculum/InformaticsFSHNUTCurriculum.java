package com.example.llogaritenoten.curriculum;

import com.example.llogaritenoten.model.Subject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InformaticsFSHNUTCurriculum {
    public static Map<Integer, List<Subject>> getCurriculum() {

        Map<Integer, List<Subject>> semesters = new HashMap<>();

        semesters.put(1, List.of(
                new Subject("Bazat e Informatikës", "Fundamentals of Informatics", 11),
                new Subject("Sisteme Logjike", "Logic Systems", 5)));

            semesters.put(2, List.of(
                new Subject("Fizikë", "Physics", 10),
                new Subject("Matematikë", "Mathematics", 12),
                new Subject("Algjebër", "Algebra", 5),
                new Subject("Struktura të dhënash nën C", "Data Structures in C", 11),
                new Subject("Anglisht", "English", 5),
                new Subject("Edukim Fizik", "Physical Education", 1)));

//y2
        semesters.put(3, List.of(
                new Subject("Sisteme Multimediale", "Multimedia Systems", 7),
                new Subject("Org. Komp. & Arkitekturë", "Computer Organization & Architecture", 6),

                new Subject("Programim në C++", "C++ Programming", 6)));


                // Semester 4
        semesters.put(4, List.of(
                new Subject("Anglisht", "English", 6),
                new Subject("Matematikë e Aplikuar", "Applied Mathematics", 11),
                new Subject("Programim Java", "Java Programming", 12),
                new Subject("Algoritmikë", "Algorithmics", 6),
                new Subject("Lëndë me zgjedhje I", "Elective Course I", 6)));

        // Semester 5
        semesters.put(5, List.of(
                new Subject("Teori gjuhësh", "Theory of Languages", 5)));

        // Semester 6
        semesters.put(6, List.of(

                new Subject("Sisteme operimi", "Operating Systems", 10),
                new Subject("Rrjetat", "Networks", 9),
                new Subject("Databaza nën Oracle", "Oracle Databases", 9),
                new Subject("Inxhinieri Softi", "Software Engineering", 5),
                new Subject("Lëndë me zgjedhje II", "Elective Course II", 4),
                new Subject("Programim në web", "Web Programming", 10),
                new Subject("Provim Diplome", "Diploma Exam", 8)));

        return semesters;
    }
}