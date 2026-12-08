package com.example.llogaritenoten.curriculum;

import com.example.llogaritenoten.model.Subject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class FinanceUTCurriculum {
     public static Map<Integer, List<Subject>> getCurriculum(){

         Map <Integer, List<Subject>> semesters = new HashMap<>();

         semesters.put(1, List.of(
                 new Subject("Hyrje në Ekonomi", "Introduction to Economics" , 7 ),
                 new Subject("Bazat e Marketingut", "Basics of Marketing" , 6 ),
                 new Subject("Manaxhim", "Management" , 6 ),
                 new Subject("Lëndë me zgjedhje", "Elective Course 1" , 4 ),
                 new Subject("Gjuhë e huaj 1", "Foreign Language 1" , 4 )));

         semesters.put(2, List.of(
                 new Subject("Mikroekonomi", "Microeconomics" , 7 ),
                 new Subject("Matematikë në Financë", "Financial Mathematics" , 6 ),
                 new Subject("Komunikimi në Biznes", "Business Communication" , 6 ),
                 new Subject("Bazat e Financës", "Basics of Finance" , 7 ),
                 new Subject("Gjuhë e huaj 2", "Foreign Language 2" , 4 )));

         semesters.put(3, List.of(
                 new Subject("Makroekonomi", "Macroeconomics", 6),
                 new Subject("Hyrje në Modelim Financiar", "Introduction to Financial Modeling", 7),
                 new Subject("Parimet Bazë të Kontabilitetit", "Basic Accounting Principles", 7),
                 new Subject("Baza Statistike", "Basics of Statistics", 6),
                 new Subject("Lëndë me zgjedhje 2", "Elective Course 2", 4)
         ));

         semesters.put(4, List.of(
                 new Subject("Kontabilitet Financiar", "Financial Accounting", 6),
                 new Subject("Informatikë", "Informatics", 7),
                 new Subject("Statistikë e Zbatuar", "Applied Statistics", 5),
                 new Subject("E drejtë biznesi", "Business Law", 5),
                 new Subject("Investime", "Investments", 6)
         ));

         semesters.put(5, List.of(
                 new Subject("Drejtim Financiar", "Financial Management", 7),
                 new Subject("Manaxhimi i Burimeve Njerëzore", "Human Resource Management", 5),
                 new Subject("Manaxhimi i Operacioneve", "Operations Management", 5),
                 new Subject("Kontabilitet Kosto", "Cost Accounting", 6),
                 new Subject("Paraja dhe Banka", "Money and Banking", 6)
         ));

         semesters.put(6, List.of(
                 new Subject("Taksim Biznesi", "Business Taxation", 6),
                 new Subject("Kontabilitet Drejtimi", "Management Accounting", 6),
                 new Subject("Manaxhim Marketingu", "Marketing Management", 5),
                 new Subject("Lëndë me zgjedhje 3", "Elective Course 3", 4),
                 new Subject("Lëndë me zgjedhje 4", "Elective Course 4", 4),
                 new Subject("Praktika", "Internship", 4),
                 new Subject("Diplomë", "Thesis", 6)
         ));

         return semesters;
     }}
