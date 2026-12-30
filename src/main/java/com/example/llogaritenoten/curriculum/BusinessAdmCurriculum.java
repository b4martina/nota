package com.example.llogaritenoten.curriculum;

import com.example.llogaritenoten.model.Subject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class BusinessAdmCurriculum {
    public static Map<Integer, List<Subject>> getCurriculum() {

        Map<Integer, List<Subject>> semesters = new HashMap<>();

        // Semester 1
        semesters.put(1, List.of(
                new Subject("Hyrje në Ekonomi", "Introduction to Economics", 7),
                new Subject("Bazat e Marketingut", "Basics of Marketing", 7),
                new Subject("Manaxhim", "Management", 7),
                new Subject("Komunikim në Biznes", "Business Communication", 6),
                new Subject("Gjuhë e Huaj 1", "Foreign Language 1", 4)));

        // Semester 2
        semesters.put(2, List.of(
                new Subject("Mikroekonomi", "Microeconomics", 6),
                new Subject("Lëndë me zgjedhje", "Elective Course", 5),
                new Subject("Matematikë Biznesi", "Business Mathematics", 6),
                new Subject("Bazat e Financës", "Finance Fundamentals", 6),
                new Subject("Gjuhë e Huaj 2", "Foreign Language 2", 4)));

        // Semester 3
        semesters.put(3, List.of(
                new Subject("Makroekonomi", "Macroeconomics", 6),
                new Subject("E Drejtë Biznesi", "Business Law", 5),
                new Subject("Parime Bazë të Kontabilitetit", "Basic Principles of Accounting", 6),
                new Subject("Baza Statistike", "Statistical Foundations", 6),
                new Subject("Lëndë me zgjedhje", "Elective course", 4)));

        // Semester 4
        semesters.put(4, List.of(
                new Subject("Kontabilitet Financiar", "Financial Accounting", 6),
                new Subject("Informatikë", "Informatics", 7),
                new Subject("Statistikë e Zbatuar", "Applied Statistics", 6),
                new Subject("Etikë Biznesi", "Business Ethics", 6),
                new Subject("Investime", "Investments", 6)));

        // ==================== VITI I TRETË ====================
        // Semester 5
        semesters.put(5, List.of(
                new Subject("Sipërmarrja dhe Biznesi i Vogël", "Entrepreneurship and Small Business Management", 5),
                new Subject("Manaxhim Financiar", "Financial Management", 5),
                new Subject("Manaxhimi i Operacioneve", "Operations Management", 6),
                new Subject("Sjellje Organizative", "Organizational Behavior", 6),
                new Subject("Manaxhim Strategjik", "Strategic Management", 6)));

        // Semester 6
        semesters.put(6, List.of(
                new Subject("Biznes Ndërkombëtar", "International Business", 5),
                new Subject("Kontabilitet Kosto Drejtimi", "Cost and Management Accounting", 5),
                new Subject("Manaxhim Marketingu", "Marketing Management", 6),
                new Subject("Manaxhimi i Burimeve Njerëzore", "Human Resource Management", 6),
                new Subject("Lëndë me zgjedhje", "Elective course", 5),
                new Subject("Praktika", "Internship", 3),
                new Subject("Diploma", "Diploma Thesis", 6)));

        return semesters;
    }
}