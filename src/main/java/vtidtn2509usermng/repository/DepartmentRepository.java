package vtidtn2509usermng.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import vtidtn2509usermng.entity.Departments;

public interface DepartmentRepository extends JpaRepository<Departments, Integer> {
}
