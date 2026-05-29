package re.hakathon1.repository;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import org.springframework.data.repository.query.Param;
import org.springframework.stereotype.Repository;

import re.hakathon1.entity.Car;

@Repository
public interface CarRepository extends JpaRepository<Car, Long> {

    @Query("SELECT m FROM Car m WHERE m.isDeleted = false AND " +
            "(:keyword IS NULL OR LOWER(m.model) LIKE LOWER(CONCAT('%', :keyword, '%')) OR " +
            "LOWER(m.brand) LIKE LOWER(CONCAT('%', :keyword, '%')))")
    static Page<Car> findByKeyword(@Param("keyword") String keyword, Pageable pageable) {
        return null;
    }

    @Query("SELECT m FROM Car m WHERE m.id = :id AND m.isDeleted = false")
    java.util.Optional<Car> findActiveById(@Param("id") Long id);
}
