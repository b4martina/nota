package com.example.llogaritenoten.curriculum;

import com.example.llogaritenoten.model.Subject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class IE0UTCurriculum {
    public static Map<Integer, List<Subject>> getCurriculum (){

        Map <Integer, List<Subject>> semesters = new HashMap<>();

                semesters.put(1, List.of(
                        new Subject("Hyrje në Informatikë", "Introduction to Computer Science", 7),
                        new Subject("Arkitekturë Kompjuteri", "Computer Architecture", 6),
                        new Subject("Multimedia", "Multimedia", 5), //??
                        new Subject("Matematikë 1", "Mathematics 1", 6),
                        new Subject("Hyrje në Ekonomi", "Introduction to Economics", 5),
                        new Subject("Gjuhë e Huaj 1 (Anglisht)", "Foreign Language 1 (English)", 3)
                ));

                semesters.put(2, List.of(
                        new Subject("Strukturat e të Dhënave", "Data Structure", 6),
                        new Subject("Matematikë 2", "Mathematics 2", 5),
                        new Subject("Marketing", "Marketing", 4),
                        new Subject("Manaxhim", "Management", 4),
                        new Subject("Programim në C++", "Programming in C++", 5),
                        new Subject("Gjuhë e Huaj 2", "Foreign Language 2", 3)
                ));

                semesters.put(3, List.of(
                        new Subject("Matematikë e Aplikuar", "Applied Mathematics", 6),
                        new Subject("Bazat e Statistikës", "Basics of Statistics", 6),
                        new Subject("Mikroekonomi", "Microeconomics", 6),
                        new Subject("Programim në Java", "Java Programming", 6),
                        new Subject("Algoritmikë", "Algorithmics", 6)

                ));

                semesters.put(4, List.of(
                        new Subject("Sisteme Shfrytezimi", "Operating Systems", 7),
                        new Subject("Makroekonomi", "Macroeconomics", 6),
                        new Subject("Kontabilitet Financiar", "Financial Accounting", 6),
                        new Subject("Shkrim Akademik", "Academic Writing", 4),
                        new Subject("Statistikë e Aplikuar", "Applied Statistics", 6)
                ));

                semesters.put(5, List.of(
                        new Subject("Komunikimi i të Dhënave dhe Rrjetet Kompjuterike", "Data Communication and Computer Networks", 6),
                        new Subject("Siguria e Informacionit", "Information Security", 5),
                        new Subject("Ekonometrikë", "Econometrics", 6),
                        new Subject("Manaxhim Financiar", "Financial Management", 6),
                        new Subject("Sistemet e Informacionit të Menaxhimit", "Management Information Systems", 7)
                ));

                semesters.put(6, List.of(
                        new Subject("Çështje Ligjore në IT", "IT Legal Issues", 4),
                        new Subject("Programim në Web", "Web Programming", 6),
                        new Subject("Sisteme të Bazave të të Dhënave", "Database Systems", 7),
                        new Subject("Praktikë", "Internship", 4),
                        new Subject("Mikrotezë", "Microthesis", 6),
                        new Subject("Elective Course", "Elective Course", 5)));

                return semesters;
            }
        }
