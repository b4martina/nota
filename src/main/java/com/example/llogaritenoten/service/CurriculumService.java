package com.example.llogaritenoten.service;

import com.example.llogaritenoten.curriculum.CurriculumConfig;
import com.example.llogaritenoten.model.Faculty;
import com.example.llogaritenoten.model.StudyPrograms;
import com.example.llogaritenoten.model.Subject;
import com.example.llogaritenoten.model.University;
import org.springframework.stereotype.Service;

import java.util.ArrayList;
import java.util.Arrays;
import java.util.List;
import java.util.Map;

@Service
public class CurriculumService {
    private final Map<University, Map<Faculty, Map<StudyPrograms, Map<Integer, List<Subject>>>>> curricula;



    private CurriculumConfig curriculumConfig;

    public CurriculumService(Map<University, Map<Faculty, Map<StudyPrograms, Map<Integer, List<Subject>>>>> curricula, CurriculumConfig curriculumConfig) {
        this.curricula = curricula;
        this.curriculumConfig = curriculumConfig;
    }


    public List<University> getAllUniversities() {
    return Arrays.asList(University.values());
    }

    public List<Faculty> getAllFaculties(University university) {
        return new ArrayList<>(curricula.get(university).keySet());
    }


    public List<StudyPrograms> getStudyPrograms(University university, Faculty faculty) {
       return new ArrayList<>(curricula.get(university).get(faculty).keySet());
    }


    public List<Integer> getSemesters(University university, Faculty faculty, StudyPrograms studyPrograms) {
        return new ArrayList<>(
                curricula.get(university).get(faculty).get(studyPrograms).keySet()
        );
    }

    public List<Subject> getSubjects(University university, Faculty faculty, StudyPrograms studyPrograms, List<Integer> semesters) {

        List<Subject> subjects = new ArrayList<>();
        for (Integer semester : semesters) {
            subjects.addAll(
                    curricula.get(university)
                            .get(faculty)
                            .get(studyPrograms)
                            .get(semester)
            );

            //  return curricula.get(university).get(faculty).get(studyPrograms).get(semesters);
    }
        return subjects;
}}
