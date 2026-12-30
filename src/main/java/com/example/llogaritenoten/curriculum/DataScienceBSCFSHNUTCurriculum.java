package com.example.llogaritenoten.curriculum;

import com.example.llogaritenoten.model.Subject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class DataScienceBSCFSHNUTCurriculum {
    public static Map<Integer, List<Subject>> getCurriculum() {

        Map<Integer, List<Subject>> semesters = new HashMap<>();

        // ==================== VITI I PARË ====================
        // Semester 1
        semesters.put(1, List.of(
                new Subject("Kalkulus A", "Calculus A", 6),
                new Subject("Algjebër Lineare", "Linear Algebra", 6),
                new Subject("Bazat e Programimit", "Programming Fundamentals", 6),
                new Subject("Hyrje në Data Science", "Introduction to Data Science", 6),
                new Subject("Probabilitet dhe Statistikë 1", "Probability and Statistics 1", 6),
                new Subject("Struktura Diskrete dhe Algoritme", "Discrete Structures and Algorithms", 9)));

        // Semester 2
        semesters.put(2, List.of(
                new Subject("Kalkulus 2", "Calculus 2", 6),
                new Subject("Strukturë të Dhënash", "Data Structures", 6),
                new Subject("Përpunimi dhe vizualizimi i të dhënave", "Data Processing and Visualization", 6),
                new Subject("Algjebra Matricore me Aplikime", "Matrix Algebra with Applications", 3)));

        // ==================== VITI I DYTË ====================
        // Semester 3
        semesters.put(3, List.of(
                new Subject("Kalkulus i Avancuar", "Advanced Calculus", 6),
                new Subject("Bazë të dhënash", "Databases", 6),
                new Subject("Probabilitet dhe Statistikë 2", "Probability and Statistics 2", 7.5),
                new Subject("Scientific Computing", "Scientific Computing", 6),
                new Subject("Programim i orientuar me objekte", "Object-Oriented Programming", 4.5)));

        // Semester 4
        semesters.put(4, List.of(
                new Subject("Data mining dhe Big Data", "Data Mining and Big Data", 6),
                new Subject("Optimizim", "Optimization", 10.5),
                new Subject("Metoda Numerike për Data Science", "Numerical Methods for Data Science", 6),
                new Subject("Statistikë e avancuar", "Advanced Statistics", 7.5)));

        // ==================== VITI I TRETË ====================
        // Semester 5
        semesters.put(5, List.of(
                new Subject("Analiza dhe Modelimi i Rrjetave Komplekse", "Complex Network Analysis and Modeling", 6),
                new Subject("Machine Learning", "Machine Learning", 6),
                new Subject("Përpunim Sinjali", "Signal Processing", 6),
                new Subject("Analizë të dhënash", "Data Analysis", 6),
                new Subject("Lëndë me zgjedhje 1", "Elective Course 1", 3)));

        // Semester 6
        semesters.put(6, List.of(
                new Subject("Lëndë me zgjedhje 2", "Elective Course 2", 3),
                new Subject("Praktikë Profesionale", "Professional Internship", 16),
                new Subject("Projekt në Data Science dhe Sisteme", "Project in Data Science and Systems", 6),
                new Subject("Provim Diplome", "Diploma Exam", 8)));

        return semesters;
    }
}