
package com.student.studentmarkmanagement.service;

import java.util.List;

import org.springframework.data.domain.PageRequest;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import com.student.studentmarkmanagement.dto.StudentMarkDTO;
import com.student.studentmarkmanagement.entity.StudentMark;
import com.student.studentmarkmanagement.repository.MarkRepository;

@Service
@Transactional
public class MarkServiceImpl implements MarkService {

    private final MarkRepository markRepository;

    public MarkServiceImpl(MarkRepository markRepository) {
        this.markRepository = markRepository;
    }

    @Override
    public StudentMarkDTO createMark(StudentMarkDTO dto) {
        return toDto(markRepository.save(toEntity(dto)));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getAllMarks() {
        return markRepository.findAll().stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public StudentMarkDTO getMarkById(Integer id) {
        return toDto(findMark(id));
    }

    @Override
    public StudentMarkDTO updateMark(Integer id, StudentMarkDTO dto) {
        StudentMark mark = findMark(id);
        mark.setStudentName(dto.getStudentName());
        mark.setSubject(dto.getSubject());
        mark.setMarks(dto.getMarks());
        mark.setExamDate(dto.getExamDate());
        return toDto(markRepository.save(mark));
    }

    @Override
    public void deleteMark(Integer id) {
        markRepository.delete(findMark(id));
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getMarksByThreshold(Integer minMarks) {
        return markRepository.findByMarksGreaterThanEqual(minMarks)
                .stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getMarksBySubject(String subject) {
        return markRepository.findBySubjectIgnoreCase(subject)
                .stream().map(this::toDto).toList();
    }

    @Override
    @Transactional(readOnly = true)
    public List<StudentMarkDTO> getTopMarks(Integer limit) {
        return markRepository.findAll(
                PageRequest.of(0, limit,
                org.springframework.data.domain.Sort.by(
                org.springframework.data.domain.Sort.Direction.DESC, "marks")))
                .getContent().stream().map(this::toDto).toList();
    }

    private StudentMark findMark(Integer id) {
        return markRepository.findById(id)
                .orElseThrow(() -> new IllegalArgumentException("Mark record not found: " + id));
    }

    private StudentMark toEntity(StudentMarkDTO dto) {
        StudentMark mark = new StudentMark();
        mark.setStudentName(dto.getStudentName());
        mark.setSubject(dto.getSubject());
        mark.setMarks(dto.getMarks());
        mark.setExamDate(dto.getExamDate());
        return mark;
    }

    private StudentMarkDTO toDto(StudentMark mark) {
        StudentMarkDTO dto = new StudentMarkDTO();
        dto.setStudentId(mark.getStudentId());
        dto.setStudentName(mark.getStudentName());
        dto.setSubject(mark.getSubject());
        dto.setMarks(mark.getMarks());
        dto.setExamDate(mark.getExamDate());
        return dto;
    }
}
