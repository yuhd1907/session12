package ra.edu.repository;

import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.repository.JpaRepository;
import org.springframework.data.jpa.repository.Query;
import ra.edu.model.Transaction;

import java.util.List;

public interface TransactionRepository extends JpaRepository<Transaction, Long> {

    @Query("SELECT t.supplyId, SUM(t.amount) FROM Transaction t WHERE t.type='EXPORT' AND DATE(t.createdAt)=CURRENT_DATE GROUP BY t.supplyId")
    List<Object[]> getDailyExport();

    @Query("SELECT t.supplyId, SUM(t.amount) as total FROM Transaction t WHERE t.type='EXPORT' GROUP BY t.supplyId ORDER BY total DESC")
    List<Object[]> getTopExport(Pageable pageable);
}
