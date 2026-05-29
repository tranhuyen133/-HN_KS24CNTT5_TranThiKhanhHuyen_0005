package re.hakathon1.dto;

import lombok.Data;
import re.hakathon1.entity.CarStatus;

@Data
public class CarResponseDTO {
    private Long id;
    private String model;
    private String brand;
    private Double price;
    private CarStatus status;
}