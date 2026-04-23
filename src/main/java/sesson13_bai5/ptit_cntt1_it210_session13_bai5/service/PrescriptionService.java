package sesson13_bai5.ptit_cntt1_it210_session13_bai5.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import sesson13_bai5.ptit_cntt1_it210_session13_bai5.dto.PrescriptionDTO;
import sesson13_bai5.ptit_cntt1_it210_session13_bai5.dto.PrescriptionDetailDTO;
import sesson13_bai5.ptit_cntt1_it210_session13_bai5.model.*;

@Service
@Transactional
@RequiredArgsConstructor
public class PrescriptionService {

    private final SessionFactory sessionFactory;

    public void save(PrescriptionDTO dto) {

        Session session = sessionFactory.getCurrentSession();

        // tạo entity cha
        Prescription prescription = new Prescription();
        prescription.setPatientName(dto.getPatientName());

        // map detail
        for (PrescriptionDetailDTO d : dto.getDetails()) {

            // bỏ qua dòng rỗng
            if (d.getMedicineId() == null) continue;

            PrescriptionDetail detail = new PrescriptionDetail();

            Medicine medicine = session.get(Medicine.class, d.getMedicineId());

            detail.setMedicine(medicine);
            detail.setQuantity(d.getQuantity());

            prescription.addDetail(detail);
        }

        session.persist(prescription);
    }
}