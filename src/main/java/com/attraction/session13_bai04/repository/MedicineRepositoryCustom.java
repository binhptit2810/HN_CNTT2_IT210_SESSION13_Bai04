package com.attraction.session13_bai04.repository;

import com.attraction.session13_bai04.entity.Medicine;

import java.time.LocalDate;
import java.util.List;

public interface MedicineRepositoryCustom {

    List<Medicine> findExpiredMedicines(LocalDate currentDate);
}

