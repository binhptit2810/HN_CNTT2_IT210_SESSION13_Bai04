package com.attraction.session13_bai04.repository;

import com.attraction.session13_bai04.entity.Medicine;
import org.springframework.data.jpa.repository.JpaRepository;

public interface MedicineRepository extends JpaRepository<Medicine, Long>, MedicineRepositoryCustom {
}

