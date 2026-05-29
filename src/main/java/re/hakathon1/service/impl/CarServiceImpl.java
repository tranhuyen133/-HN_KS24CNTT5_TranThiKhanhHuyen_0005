package re.hakathon1.service.impl;


import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.Pageable;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;
import re.hakathon1.dto.CarRequestDTO;
import re.hakathon1.dto.CarResponseDTO;
import re.hakathon1.entity.Car;
import re.hakathon1.exception.ResourceNotFoundException;
import re.hakathon1.repository.CarRepository;
import re.hakathon1.service.CarService;


@Service
@RequiredArgsConstructor

public class CarServiceImpl implements CarService {

    private final CarRepository carRepository;

    @Override
    @Transactional
    public CarResponseDTO create(CarRequestDTO requestDTO) {
       Car car = Car.builder()
                .model(requestDTO.getModel())
                .brand(requestDTO.getBrand())
                .price(requestDTO.getPrice())
                .status(requestDTO.getStatus())
                .isDeleted(false)
                .build();

        Car saved = CarRepository.save(car);
        return mapToResponse(saved);
    }

    @Override
    public Page<CarResponseDTO> getAll(String keyword, Pageable pageable) {
        return CarRepository.findByKeyword(keyword, pageable).map(this::mapToResponse);
    }

    @Override
    @Transactional
    public CarResponseDTO updatePut(Long id,CarRequestDTO requestDTO) {
       Car car = carRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe với ID: " + id));


        car.setModel(requestDTO.getModel());
        car.setBrand(requestDTO.getBrand());
        car.setPrice(requestDTO.getPrice());
        car.setStatus(requestDTO.getStatus());

        return mapToResponse(carRepository.save(car));
    }

    @Override
    @Transactional
    public CarResponseDTO updatePatch(Long id, CarRequestDTO requestDTO) {
       Car car = carRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe với ID: " + id));


        if (requestDTO.getModel() != null && !requestDTO.getModel().isBlank()) {
            car.setModel(requestDTO.getModel());
        }
        if (requestDTO.getBrand() != null && !requestDTO.getBrand().isBlank()) {
            car.setBrand(requestDTO.getBrand());
        }
        if (requestDTO.getPrice() != null) {
            if (requestDTO.getPrice() <= 0) throw new IllegalArgumentException("Giá bán phải lớn hơn 0");
            car.setPrice(requestDTO.getPrice());
        }
        if (requestDTO.getStatus() != null) {
            car.setStatus(requestDTO.getStatus());
        }

        return mapToResponse(carRepository.save(car));
    }

    @Override
    @Transactional
    public void delete(Long id) {
       Car car = carRepository.findActiveById(id)
                .orElseThrow(() -> new ResourceNotFoundException("Không tìm thấy xe với ID: " + id));

        car.setIsDeleted(true);
        carRepository.save(car);
    }

    private CarResponseDTO mapToResponse(Car car) {
        CarResponseDTO response = newCarResponseDTO();
        response.setId(car.getId());
        response.setModel(car.getModel());
        response.setBrand(car.getBrand());
        response.setPrice(car.getPrice());
        response.setStatus(car.getStatus());
        return response;
    }

        private CarResponseDTO newCarResponseDTO() {
            return new CarResponseDTO();
        }


}