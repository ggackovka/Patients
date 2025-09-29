package org.example.patients;

import jakarta.persistence.criteria.Predicate;
import org.springframework.data.jpa.domain.Specification;

import java.time.LocalDate;
import java.util.ArrayList;
import java.util.List;

public class PatientSpecifications {
    public static Specification<Patient> hasName(String name) {
        return (root, query, criteriaBuilder) -> {
            if (name == null || name.isEmpty()) {
                return criteriaBuilder.conjunction();
            }
            String[] nameParts = name.split("\\s+");

//            Predicate p1 = criteriaBuilder.equal(criteriaBuilder.lower(root.get("firstName")), nameParts[1].toLowerCase());
//            Predicate p2 = criteriaBuilder.equal(criteriaBuilder.lower(root.get("lastName")), nameParts[0].toLowerCase());
//            Predicate p3 = criteriaBuilder.equal(criteriaBuilder.lower(root.get("middleName")), nameParts[2].toLowerCase());
//
//            return criteriaBuilder.and(p1, p2 ,p3);

            List<Predicate> predicates = new ArrayList<>();

            for (String part : nameParts) {
                if (!part.isEmpty()) {
                    String likePattern = "%" + part.toLowerCase() + "%";
                    Predicate p1 = criteriaBuilder.like(criteriaBuilder.lower(root.get("firstName")), likePattern);
                    Predicate p2 = criteriaBuilder.like(criteriaBuilder.lower(root.get("lastName")), likePattern);
                    Predicate p3 = criteriaBuilder.like(criteriaBuilder.lower(root.get("middleName")), likePattern);
                    predicates.add(criteriaBuilder.or(p1, p2, p3));
                }
            }

            return predicates.isEmpty()
                    ? criteriaBuilder.conjunction()
                    : criteriaBuilder.and(predicates.toArray(new Predicate[0]));
        };
    }

    public static Specification<Patient> hasGender(String gender) {
        return (root, query, criteriaBuilder) ->
                (gender == null || gender.isEmpty()) ?
                        criteriaBuilder.conjunction() :
                        criteriaBuilder.equal(root.get("gender"), gender);
    }

    public static Specification<Patient> inAgeRange(Integer startAge, Integer endAge) {
        return (root, query, criteriaBuilder) -> {
            if (startAge == null && endAge == null) {
                return criteriaBuilder.conjunction();
            }

            LocalDate now = LocalDate.now();
            LocalDate startDate = (endAge != null) ? now.minusYears(endAge + 1L).plusDays(1) : null;
            LocalDate endDate = (startAge != null) ? now.minusYears(startAge) : null;

                return criteriaBuilder.between(root.get("birthday"), startDate, endDate);
        };
    }
}
