package re.hakathon1.controller;

import jakarta.validation.Valid;
import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;
import re.hakathon1.dto.CarRequestDTO;
import re.hakathon1.dto.CarResponseDTO;
import re.hakathon1.service.CarService;

import java.awt.print.Pageable;

@RestController
@RequestMapping("/api/v1/cars")
@RequiredArgsConstructor
public class CarController {

    private final CarService carService;

    @PostMapping
    public ResponseEntity<CarResponseDTO> create(@Valid @RequestBody CarRequestDTO requestDTO) {
        return new ResponseEntity<>(carService.create(requestDTO), HttpStatus.CREATED);
    }

    @GetMapping
    public ResponseEntity<Page<CarResponseDTO>> getAll(
            @RequestParam(value = "keyword", required = false) String keyword,
            @RequestParam(value = "page", defaultValue = "0") int page,
            @RequestParam(value = "size", defaultValue = "10") int size) {

        Pageable pageable = (Pageable) PageRequest.of(page, size);
        return ResponseEntity.ok(carService.getAll(keyword, (org.springframework.data.domain.Pageable) pageable));
    }

    @PutMapping("/{id}")
    public ResponseEntity<CarResponseDTO> updatePut(
            @PathVariable Long id,
            @Valid @RequestBody CarRequestDTO requestDTO) {
        return ResponseEntity.ok(carService.updatePut(id, requestDTO));
    }

    @PatchMapping("/{id}")
    public ResponseEntity<CarResponseDTO> updatePatch(
            @PathVariable Long id,
            @RequestBody CarRequestDTO requestDTO) {
        return ResponseEntity.ok(carService.updatePatch(id, requestDTO));
    }

    @DeleteMapping("/{id}")
    public ResponseEntity<String> delete(@PathVariable Long id) {
        carService.delete(id);
        return ResponseEntity.ok("Xóa thông tin xe thành công (Soft Delete).");
    }
}

