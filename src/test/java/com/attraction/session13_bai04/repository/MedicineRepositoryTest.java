package com.attraction.session13_bai04.repository;

import com.attraction.session13_bai04.entity.Medicine;
import org.junit.jupiter.api.Test;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.boot.test.context.SpringBootTest;

import java.time.LocalDate;
import java.util.List;

import static org.assertj.core.api.Assertions.assertThat;

@SpringBootTest
class MedicineRepositoryTest {

    @Autowired
    private MedicineRepository medicineRepository;

    @Test
    void shouldReturnOnlyExpiredMedicines() {
        LocalDate today = LocalDate.now();

        medicineRepository.save(new Medicine("Paracetamol", today.minusDays(10)));
        medicineRepository.save(new Medicine("Vitamin C", today.plusDays(15)));
        medicineRepository.save(new Medicine("Amoxicillin", today.minusDays(1)));
        medicineRepository.save(new Medicine("Omega 3", today));

        List<Medicine> expiredMedicines = medicineRepository.findExpiredMedicines(today);

        assertThat(expiredMedicines)
                .extracting(Medicine::getName)
                .containsExactly("Paracetamol", "Amoxicillin");
    }
}


