package ra.edu.controller;

import lombok.RequiredArgsConstructor;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import ra.edu.dto.ApiResponse;
import ra.edu.model.Supply;
import ra.edu.service.SupplyService;

import java.util.Map;

@RestController
@RequestMapping("/api/v1/supplies")
@RequiredArgsConstructor
public class SupplyController {

    private final SupplyService service;

    @PostMapping
    public ResponseEntity<?> create(@RequestBody Supply req) {
        return ResponseEntity.status(201)
                .body(new ApiResponse<>(201, "Created", service.create(req)));
    }

    @GetMapping
    public ApiResponse<?> getAll() {
        return new ApiResponse<>(200, "OK", service.getAll());
    }

    @GetMapping("/search")
    public ApiResponse<?> search(@RequestParam String name) {
        return new ApiResponse<>(200, "OK", service.search(name));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<?> delete(@PathVariable Long id) {
        service.delete(id);
        return ResponseEntity.noContent().build();
    }

    @PatchMapping("/{id}/export")
    public ApiResponse<?> export(@PathVariable Long id, @RequestBody Map<String,Integer> req) {
        service.export(id, req.get("amount"));
        return new ApiResponse<>(200, "Export success", null);
    }

    @PatchMapping("/{id}/import")
    public ApiResponse<?> importS(@PathVariable Long id, @RequestBody Map<String,Integer> req) {
        service.importSupply(id, req.get("amount"));
        return new ApiResponse<>(200, "Import success", null);
    }
}

