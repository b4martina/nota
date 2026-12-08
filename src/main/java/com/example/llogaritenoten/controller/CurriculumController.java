package com.example.llogaritenoten.controller;


import com.example.llogaritenoten.model.Faculty;
import com.example.llogaritenoten.model.StudyPrograms;
import com.example.llogaritenoten.model.Subject;
import com.example.llogaritenoten.model.University;
import com.example.llogaritenoten.service.CurriculumService;
import org.springframework.web.bind.annotation.*;

import java.util.List;

@RestController
@RequestMapping("/api/curriculum")
public class CurriculumController {
    private final CurriculumService curriculumService;
    public CurriculumController(CurriculumService curriculumService) {
        this.curriculumService = curriculumService;}

    @GetMapping("/university")
    public List <University> getUniversity(){
        return curriculumService.getAllUniversities();
    }

    @GetMapping("/{university}/faculty")
    public List<Faculty> getFaculty(@PathVariable University university){
        return curriculumService.getAllFaculties(university);
    }


    @GetMapping("/{university}/{faculty}/studyPrograms")
    public List<StudyPrograms> getStudyPrograms (@PathVariable University university , @PathVariable Faculty faculty){
        return curriculumService.getStudyPrograms(university, faculty);
    }
    @GetMapping("/{university}/{faculty}/{studyPrograms}/semesters")
    public List<Integer> getSemesters (@PathVariable University university, @PathVariable Faculty faculty , @PathVariable StudyPrograms studyPrograms){
        return curriculumService.getSemesters(university, faculty, studyPrograms);
    }

    @GetMapping("/{university}/{faculty}/{studyPrograms}/{semesters}/subjects")
    public List<Subject> getSubjects (@PathVariable University university, @PathVariable Faculty faculty , @PathVariable StudyPrograms studyPrograms ,@PathVariable List<Integer> semesters ){
        return curriculumService.getSubjects(university, faculty, studyPrograms, semesters);
    }



}
