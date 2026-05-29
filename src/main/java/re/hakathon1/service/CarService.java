package re.hakathon1.service;

import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import re.hakathon1.dto.CarRequestDTO;
import re.hakathon1.dto.CarResponseDTO;

public interface CarService {
    CarResponseDTO create(CarRequestDTO requestDTO);

    Page<CarResponseDTO> getAll(String keyword, Pageable pageable);

    CarResponseDTO updatePut(Long id, CarRequestDTO requestDTO);

    CarResponseDTO updatePatch(Long id, CarRequestDTO requestDTO);

    void delete(Long id);
}
