package sesson13_bai5.ptit_cntt1_it210_session13_bai5.dto;

import jakarta.validation.constraints.Min;
import jakarta.validation.constraints.NotNull;
import lombok.Data;

@Data
public class PrescriptionDetailDTO {

    @NotNull(message = "Chọn thuốc")
    private Long medicineId;

    @Min(value = 0, message = "Số lượng không được âm")
    private int quantity;
}