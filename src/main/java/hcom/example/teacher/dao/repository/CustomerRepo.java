package hcom.example.teacher.dao.repository;

import hcom.example.teacher.dao.entity.CustomEntity;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.JpaSpecificationExecutor;

public interface CustomerRepo extends JpaRepository<CustomEntity,Long> , JpaSpecificationExecutor<CustomEntity> {
}
