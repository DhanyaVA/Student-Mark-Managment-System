
package com.student.studentmarkmanagement.controller;

import java.util.List;

import jakarta.validation.Valid;

import org.springframework.http.HttpStatus;
import org.springframework.web.bind.annotation.DeleteMapping;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.PathVariable;
import org.springframework.web.bind.annotation.PostMapping;
import org.springframework.web.bind.annotation.PutMapping;
import org.springframework.web.bind.annotation.RequestBody;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.ResponseStatus;
import org.springframework.web.bind.annotation.RestController;

import com.student.studentmarkmanagement.dto.StudentMarkDTO;
import com.student.studentmarkmanagement.service.MarkService;

@RestController
@RequestMapping("/api/v1/marks")
public class MarkController {

    private final MarkService markService;

    public MarkController(MarkService markService) {
        this.markService = markService;
    }

    // Add new student mark
    @PostMapping
    @ResponseStatus(HttpStatus.CREATED)
    public StudentMarkDTO createMark(@Valid @RequestBody StudentMarkDTO dto) {
        return markService.createMark(dto);
    }

    // Get all student marks
    @GetMapping
    public List<StudentMarkDTO> getAllMarks() {
        return markService.getAllMarks();
    }

    // Get student mark by ID
    @GetMapping("/{id}")
    public StudentMarkDTO getMarkById(@PathVariable Integer id) {
        return markService.getMarkById(id);
    }

    // Update student mark
    @PutMapping("/{id}")
    public StudentMarkDTO updateMark(
            @PathVariable Integer id,
            @Valid @RequestBody StudentMarkDTO dto) {
        return markService.updateMark(id, dto);
    }

    // Delete student mark
    @DeleteMapping("/{id}")
    @ResponseStatus(HttpStatus.NO_CONTENT)
    public void deleteMark(@PathVariable Integer id) {
        markService.deleteMark(id);
    }

    // Threshold report
    @GetMapping("/reports/threshold")
    public List<StudentMarkDTO> getMarksByThreshold(
            @RequestParam Integer minMarks) {
        return markService.getMarksByThreshold(minMarks);
    }

    // Subject-wise report
    @GetMapping("/reports/subject")
    public List<StudentMarkDTO> getMarksBySubject(
            @RequestParam String subject) {
        return markService.getMarksBySubject(subject);
    }

    // Top scorers report
    @GetMapping("/reports/top")
    public List<StudentMarkDTO> getTopMarks(
            @RequestParam Integer limit) {
        return markService.getTopMarks(limit);
    }
}
