package vtidtn2509usermng.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.EntityGraph;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import vtidtn2509usermng.entity.Departments;

import java.util.Date;
import java.util.List;

public interface DepartmentRepository extends JpaRepository<Departments, Integer> {

    @EntityGraph(attributePaths = "users")
    Page<Departments> findAll(Pageable pageable);

    @Query("""
            SELECT d FROM Departments d WHERE
            (:name IS NULL OR LOWER(d.name) LIKE LOWER(CONCAT('%', :name, '%')))
            AND (:createdFrom IS NULL OR d.createdDate >= :createdFrom)
            AND (:createdToExclusive IS NULL OR d.createdDate < :createdToExclusive)
            """)
    List<Departments> search(
            @Param("name") String name,
            @Param("createdFrom") Date createdFrom,
            @Param("createdToExclusive") Date createdToExclusive);
}
