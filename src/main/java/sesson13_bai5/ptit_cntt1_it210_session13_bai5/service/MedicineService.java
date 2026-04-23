package sesson13_bai5.ptit_cntt1_it210_session13_bai5.service;

import jakarta.transaction.Transactional;
import lombok.RequiredArgsConstructor;
import org.hibernate.Session;
import org.hibernate.SessionFactory;
import org.springframework.stereotype.Service;
import sesson13_bai5.ptit_cntt1_it210_session13_bai5.model.Medicine;

import java.time.LocalDate;
import java.util.List;

@Service
@Transactional
@RequiredArgsConstructor
public class MedicineService {

    private final SessionFactory sessionFactory;

    public List<Medicine> findAll() {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Medicine", Medicine.class)
                .list();
    }

    public List<Medicine> findExpiredMedicines(LocalDate today) {
        return sessionFactory.getCurrentSession()
                .createQuery("FROM Medicine m WHERE m.expiryDate < :today", Medicine.class)
                .setParameter("today", today)
                .getResultList();
    }
}
