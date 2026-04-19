package ge.ibsu.demo.repositories;

import ge.ibsu.demo.dto.DepartmentDTO;
import ge.ibsu.demo.entities.Department;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import java.util.List;

@Repository
public interface DepartmentRepository extends JpaRepository<Department, Long> {

    @Query("""
        SELECT new ge.ibsu.demo.dto.DepartmentDTO(
            dept.name,
            CONCAT(mgr.firstName, ' ', mgr.lastName),
            co.countryName,
            loc.city,
            loc.streetAddress
        )
        FROM Department dept
        JOIN dept.manager mgr
        JOIN dept.location loc
        JOIN loc.country co
        WHERE (:countryFilter IS NULL OR co.countryName = :countryFilter)
          AND (:cityFilter IS NULL OR loc.city = :cityFilter)
    """)
    List<DepartmentDTO> getDepartmentOverview(
            @Param("countryFilter") String countryParam,
            @Param("cityFilter") String cityParam
    );
}