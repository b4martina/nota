package com.example.llogaritenoten.curriculum;

import com.example.llogaritenoten.model.Subject;

import java.util.HashMap;
import java.util.List;
import java.util.Map;

public class InformaticsFSHNUTCurriculum {
    public static Map<Integer, List<Subject>> getCurriculum () {

        Map<Integer, List<Subject>> semesters = new HashMap<>();

        semesters.put(1, List.of(
                new Subject("Hyrje në Informatikë", "Introduction to Computer Science", 7),
                new Subject("Arkitekturë Kompjuteri", "Computer Architecture", 6),
                new Subject("Multimedia", "Multimedia", 5), //??
                new Subject("Matematikë 1", "Mathematics 1", 6),
                new Subject("Hyrje në Ekonomi", "Introduction to Economics", 5),
                new Subject("Gjuhë e Huaj 1 (Anglisht)", "Foreign Language 1 (English)", 3)
        ));
    return semesters;
    }
}
