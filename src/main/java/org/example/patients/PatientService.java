package org.example.patients;

import lombok.RequiredArgsConstructor;
import org.springframework.data.domain.Page;
import org.springframework.data.domain.PageRequest;
import org.springframework.data.domain.Pageable;
import org.springframework.data.jpa.domain.Specification;
import org.springframework.stereotype.Service;

@Service
@RequiredArgsConstructor
public class PatientService {
    private final PatientRepository patientRepository;

    public Page<Patient> getPatientsWithFilters(String fullName, String gender, Integer startAge, Integer endAge, int page, int size) {

        Specification<Patient> spec = Specification.unrestricted();
        spec = spec.and(PatientSpecifications.hasName(fullName));
        spec = spec.and(PatientSpecifications.hasGender(gender));
        spec = spec.and(PatientSpecifications.inAgeRange(startAge, endAge));

        Pageable pageable = PageRequest.of(page, size);

        return patientRepository.findAll(spec, pageable);
    }
}
