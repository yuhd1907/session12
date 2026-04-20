package ra.edu.service;

import lombok.RequiredArgsConstructor;
import lombok.extern.slf4j.Slf4j;
import org.springframework.stereotype.Service;
import ra.edu.exception.BadRequestException;
import ra.edu.exception.NotFoundException;
import ra.edu.model.Supply;
import ra.edu.model.Transaction;
import ra.edu.model.TransactionType;
import ra.edu.repository.SupplyRepository;
import ra.edu.repository.TransactionRepository;

import java.time.LocalDateTime;
import java.util.List;

@Service
@RequiredArgsConstructor
@Slf4j
public class SupplyService {

    private final SupplyRepository supplyRepository;
    private final TransactionRepository transactionRepository;

    public Supply create(Supply req) {
        if (req.getName() == null || req.getName().isBlank())
            throw new BadRequestException("Name is required");

        req.setQuantity(0);

        Supply saved = supplyRepository.save(req);
        log.info("Đã tạo mới vật tư: {} với ID: {}", saved.getName(), saved.getId());

        return saved;
    }

    public List<Supply> getAll() {
        List<Supply> list = supplyRepository.findByIsDeletedFalse();
        log.debug("Found {} supplies", list.size());
        return list;
    }

    public List<Supply> search(String name) {
        List<Supply> list = supplyRepository.findByNameContainingIgnoreCase(name);
        if (list.isEmpty()) log.info("Không tìm thấy: {}", name);
        return list;
    }

    public void delete(Long id) {
        Supply s = supplyRepository.findById(id)
                .filter(x -> !x.getIsDeleted())
                .orElseThrow(() -> new NotFoundException("Not found"));

        s.setIsDeleted(true);
        supplyRepository.save(s);
    }

    public void export(Long id, int amount) {
        Supply s = supplyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found"));

        if (s.getQuantity() < amount) {
            log.error("Export fail ID {}", id);
            throw new BadRequestException("Not enough stock");
        }

        s.setQuantity(s.getQuantity() - amount);
        supplyRepository.save(s);

        transactionRepository.save(new Transaction(null, id, TransactionType.EXPORT, amount, LocalDateTime.now()));
    }

    public void importSupply(Long id, int amount) {
        Supply s = supplyRepository.findById(id)
                .orElseThrow(() -> new NotFoundException("Not found"));

        s.setQuantity(s.getQuantity() + amount);
        supplyRepository.save(s);

        transactionRepository.save(new Transaction(null, id, TransactionType.IMPORT, amount, LocalDateTime.now()));
    }
}

