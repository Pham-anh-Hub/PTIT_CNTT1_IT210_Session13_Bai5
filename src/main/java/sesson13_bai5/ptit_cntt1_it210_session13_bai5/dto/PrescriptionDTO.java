package sesson13_bai5.ptit_cntt1_it210_session13_bai5.dto;

import jakarta.validation.constraints.NotBlank;
import lombok.Data;

import java.util.ArrayList;
import java.util.List;

@Data
public class PrescriptionDTO {

    @NotBlank(message = "Tên bệnh nhân không được để trống")
    private String patientName;

    private List<PrescriptionDetailDTO> details = new ArrayList<>();
}