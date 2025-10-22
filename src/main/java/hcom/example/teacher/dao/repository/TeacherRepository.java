package hcom.example.teacher.dao.repository;

import hcom.example.teacher.dao.entity.TeacherEntity;
import org.springframework.data.jpa.repository.JpaRepository;

public interface TeacherRepository extends JpaRepository<TeacherEntity , Long> {
}
