package sesson13_bai5.ptit_cntt1_it210_session13_bai5.model;

import jakarta.persistence.*;
import lombok.AllArgsConstructor;
import lombok.Builder;
import lombok.Data;
import lombok.NoArgsConstructor;

@Entity
@Table(name = "prescription_details")
@NoArgsConstructor
@AllArgsConstructor
@Data
@Builder
public class PrescriptionDetail {

    @Id
    @GeneratedValue(strategy = GenerationType.IDENTITY)
    private Long id;

    private int quantity;

    // liên kết tới đơn thuốc
    @ManyToOne
    @JoinColumn(name = "prescription_id")
    private Prescription prescription;

    // liên kết tới thuốc
    @ManyToOne
    @JoinColumn(name = "medicine_id")
    private Medicine medicine;
}