
package com.student.studentmarkmanagement.repository;

import java.util.List;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.stereotype.Repository;

import com.student.studentmarkmanagement.entity.StudentMark;

@Repository
public interface MarkRepository extends JpaRepository<StudentMark, Integer> {

    List<StudentMark> findByMarksGreaterThanEqual(Integer minMarks);

    List<StudentMark> findBySubjectIgnoreCase(String subject);

    List<StudentMark> findTopNByOrderByMarksDesc(Pageable pageable);
}
