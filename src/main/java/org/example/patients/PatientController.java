package org.example.patients;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.web.bind.annotation.GetMapping;
import org.springframework.web.bind.annotation.RequestMapping;
import org.springframework.web.bind.annotation.RequestParam;
import org.springframework.web.bind.annotation.RestController;

@RestController
@RequestMapping("/api/patients")
@RequiredArgsConstructor
public class PatientController {
    private final PatientService patientService;

    @GetMapping
    public Page<Patient> getPatients(
            @RequestParam(required = false) String full_name,
            @RequestParam(required = false) String gender,
            @RequestParam(required = false) Integer start_age,
            @RequestParam(required = false) Integer end_age,
            @RequestParam(defaultValue = "0") int page,
            @RequestParam(defaultValue = "50") int size) {

        return patientService.getPatientsWithFilters(full_name, gender, start_age, end_age, page, size);
    }
}
