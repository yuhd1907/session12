package ra.edu.repository;

import org.springframework.data.jpa.repository.JpaRepository;
import ra.edu.model.Supply;

import java.util.List;

public interface SupplyRepository extends JpaRepository<Supply, Long> {
    List<Supply> findByIsDeletedFalse();
    List<Supply> findByNameContainingIgnoreCase(String name);
}
