package com.attraction.session13_bai04.repository;

import com.attraction.session13_bai04.entity.Medicine;
import jakarta.persistence.EntityManager;
import org.hibernate.Session;
import org.springframework.stereotype.Repository;
import org.springframework.transaction.annotation.Transactional;

import java.time.LocalDate;
import java.util.List;

@Repository
@Transactional(readOnly = true)
public class MedicineRepositoryImpl implements MedicineRepositoryCustom {

    private final EntityManager entityManager;

    public MedicineRepositoryImpl(EntityManager entityManager) {
        this.entityManager = entityManager;
    }

    @Override
    public List<Medicine> findExpiredMedicines(LocalDate currentDate) {
        // HQL truy vấn theo tên entity/thuộc tính Java (Medicine, expiryDate),
        // nên khi đổi tên bảng/cột trong DB và cập nhật mapping @Table/@Column,
        // mã truy vấn vẫn ổn định hơn Native Query vốn phụ thuộc trực tiếp schema SQL.
        // Ngoài ra, dùng named parameter (:currentDate) giúp truyền tham số an toàn,
        // tránh nối chuỗi SQL thủ công và giảm nguy cơ SQL Injection.
        Session session = entityManager.unwrap(Session.class);
        return session.createQuery(
                        "select m from Medicine m where m.expiryDate < :currentDate order by m.expiryDate asc",
                        Medicine.class
                )
                .setParameter("currentDate", currentDate)
                .getResultList();
    }
}

