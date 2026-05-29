package re.hakathon1.dto;

import jakarta.validation.constraints.*;
import lombok.Data;
import re.hakathon1.entity.CarStatus;

@Data
public class CarRequestDTO {

    @NotBlank(message = " Tên xe không được để trống")
    private String model;

    @NotBlank(message = "Hãng xe không được để trống")
    private String brand;

    @NotNull(message = "Giá bán không được để trống")
    @DecimalMin(value = "0.01", message = "Giá bán phải lớn hơn 0")
    private Double price;

    private CarStatus status = CarStatus.AVAILABLE;

    public String getModel() {
        return model;
    }

    public void setModel(String model) {
        this.model = model;
    }

    public String getBrand() {
        return brand;
    }

    public void setBrand(String brand) {
        this.brand = brand;
    }

    public Double getPrice() {
        return price;
    }

    public void setPrice(Double price) {
        this.price = price;
    }

    public CarStatus getStatus() {
        return status;
    }

    public void setStatus(CarStatus status) {
        this.status = status;
    }
}