package com.sprint3.admission_test.infrastructure.adapter.in.web;

import com.sprint3.admission_test.application.ports.in.IMedicationUseCase;
import com.sprint3.admission_test.domain.model.Medication;
import org.springframework.beans.factory.annotation.Autowired;
import org.springframework.http.HttpStatus;
import org.springframework.http.ResponseEntity;
import org.springframework.web.bind.annotation.*;

import java.time.LocalDate;
import java.util.List;

@RestController
@RequestMapping("/api/medications")
public class MedicationController {

    @Autowired
    private IMedicationUseCase medicationUseCase;
    private Medication Medication;

    @GetMapping("/{id}")
    public ResponseEntity<Medication> getMedicationById(@PathVariable Long id) {
        return ResponseEntity.status(HttpStatus.OK).body(medicationUseCase.getMedicationById(id));
    }

    @GetMapping("category/{category}")
    public ResponseEntity<List<Medication>> findByCategoryNameExperitationDateAfter(@PathVariable String category, @RequestParam("expiration-after") LocalDate date){

    return  ResponseEntity.status(HttpStatus.OK).body((medicationUseCase.findByCategoryNameExperitationDateAfter(category, date)));
    }

    @PostMapping
    public ResponseEntity<Medication> create (@RequestBody Medication medication) {
        Medication MedicationCreated = medicationUseCase.save(Medication);
        return (ResponseEntity<Medication>) ResponseEntity.status(201);
    }

}
