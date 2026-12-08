package com.example.llogaritenoten.controller;


import com.example.llogaritenoten.model.Faculty;
import com.example.llogaritenoten.model.StudyPrograms;
import com.example.llogaritenoten.model.Subject;
import com.example.llogaritenoten.model.University;
import com.example.llogaritenoten.service.CurriculumService;
import org.springframework.stereotype.Controller;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PostMapping;

import java.util.List;

@Controller
public class CurriculumController {
    private final CurriculumService curriculumService;
    public CurriculumController(CurriculumService curriculumService) {
        this.curriculumService = curriculumService;}

    @GetMapping("/university")
    public University getUniversity(){
        return curriculumService.getAllUniversities();
    }
    @GetMapping("/faculty")
    public Faculty getFaculty(){
        return curriculumService.getAllFaculties();
    }
    @GetMapping("/studyPrograms")
    public StudyPrograms getStudyPrograms (){
        return curriculumService.getStudyPRograms();
    }
    @GetMapping("/semesters")
    public List<StudyPrograms> getSemesters (){
        return curriculumService.getSemesters();
    }

}
