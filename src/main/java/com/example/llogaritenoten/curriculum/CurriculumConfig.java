package com.example.llogaritenoten.curriculum;


import com.example.llogaritenoten.model.*;
import org.springframework.context.annotation.Bean;
import org.springframework.context.annotation.Configuration;

import java.util.HashMap;
import java.util.List;
import java.util.Map;
@Configuration
public class CurriculumConfig {
   @Bean
    public Map<University, Map<Faculty, Map<StudyPrograms , Map<Integer, List<Subject>>>>>
    curricula (){

       Map<Faculty,
                       Map<StudyPrograms,
                               Map<Integer, List<Subject>>>> unitir =
               new HashMap<>();


               Map<StudyPrograms,
                       Map<Integer, List<Subject>>> facultyOfEconomics =
               new HashMap<>();

       facultyOfEconomics.put(
               StudyPrograms.FINANCE_UT,
               FinanceUTCurriculum.getCurriculum()
       );

       unitir.put(
               Faculty.FACULTY_OF_ECONOMICS,
               facultyOfEconomics
       );


       Map<University,
               Map<Faculty,
                       Map<StudyPrograms,
                               Map<Integer, List<Subject>>>>> curricula =
               new HashMap<>();

       curricula.put(
               University.UNIVERSITY_OF_TIRANA,
               unitir
       );

       return curricula;
   }}







