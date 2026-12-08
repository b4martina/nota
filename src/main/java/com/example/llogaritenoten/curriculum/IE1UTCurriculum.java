package com.example.llogaritenoten.curriculum;

import com.example.llogaritenoten.model.Subject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IE1UTCurriculum {

    public static Map<Integer, List<Subject>> getCurriculum() {

        Map<Integer, List<Subject>> semesters = new HashMap<>();

        semesters.put(1, List.of(
                new Subject("Hyrje në Informatikë", "Introduction to Computer Science", 7),
                new Subject("Arkitekturë Kompjuteri", "Computer Architecture", 6),
                new Subject("Komunikimi i të Dhënave dhe Rrjeta Kompjuterike", "Data Communication and Computer Networks", 6),
                new Subject("Matematikë 1", "Mathematics 1", 6),
                new Subject("Hyrje në Ekonomi", "Introduction to Economics", 5),
                new Subject("Gjuhë e Huaj 1 (Anglisht)", "Foreign Language 1 (English)", 3)
        ));

        semesters.put(2, List.of(
                new Subject("Hyrje në Programim", "Introduction to Programming", 5),
                new Subject("Çështje Ligjore në IT", "IT Legal Issues", 4),
                new Subject("Matematikë 2", "Mathematics 2", 5),
                new Subject("Marketing", "Marketing", 4),
                new Subject("Manaxhim", "Management", 4),
                new Subject("Gjuhë e Huaj 2", "Foreign Language 2", 3)
        ));

        semesters.put(3, List.of(
                new Subject("Kontabilitet Financiar", "Financial Accounting", 6),
                new Subject("Matematikë Diskrete", "Discrete Mathematics", 6),
                new Subject("Bazat e Statistikës", "Basics of Statistics", 6),
                new Subject("Strukturat e të Dhënave", "Data Structures", 5),
                new Subject("Mikroekonomi", "Microeconomics", 6),
                new Subject("Programim në Java", "Programming in Java", 6)
        ));

        semesters.put(4, List.of(
                new Subject("Sistemet Operative", "Operating Systems", 5),
                new Subject("Makroekonomi", "Macroeconomics", 6),
                new Subject("Algoritmikë", "Algorithmics", 5),
                new Subject("Shkrim Akademik", "Academic Writing", 4),
                new Subject("Statistikë e Zbatuar", "Applied Statistics", 6)
        ));

        semesters.put(5, List.of(
                new Subject("Inteligjencë Artificiale", "Artificial Intelligence", 6),
                new Subject("Siguria e Informacionit", "Information Security", 5),
                new Subject("Ekonometrikë", "Econometrics", 6),
                new Subject("Manaxhim Financiar", "Financial Management", 6),
                new Subject("Sistemet e Informacionit të Menaxhimit", "Management Information Systems", 7)
        ));

        semesters.put(6, List.of(
                new Subject("Lëndë me Zgjedhje 1", "Elective Course 1", 5),
                new Subject("Programim në Web", "Web Programming", 6),
                new Subject("Sisteme Bazash të të Dhënave", "Database Systems", 7),
                new Subject("Praktikë", "Practice", 4),
                new Subject("Mikrotezë", "Microthesis", 6)
        ));

        return semesters;
    }
}