package com.student.studentmarkmanagement.service;

import java.util.List;

import com.student.studentmarkmanagement.dto.StudentMarkDTO;

public interface MarkService {
    StudentMarkDTO createMark(StudentMarkDTO dto);
    List<StudentMarkDTO> getAllMarks();
    StudentMarkDTO getMarkById(Integer id);
    StudentMarkDTO updateMark(Integer id, StudentMarkDTO dto);
    void deleteMark(Integer id);

    // Report methods
    List<StudentMarkDTO> getMarksByThreshold(Integer minMarks);

    List<StudentMarkDTO> getMarksBySubject(String subject);

    List<StudentMarkDTO> getTopMarks(Integer limit);

}

