package com.sprint3.admission_test.application.ports.out;

import com.sprint3.admission_test.domain.model.Medication;

import java.time.LocalDate;
import java.util.List;
import java.util.Optional;

public interface IMedicationRepository {

    Optional<Medication> findById(Long id);
    List<Medication> findByCategoryNameAndExpirationDateAfter(String categoryName, LocalDate expirationDate);

    Medication create(Medication medication);

    Medication save(Medication medication);
}
