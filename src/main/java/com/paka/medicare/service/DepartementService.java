package com.paka.medicare.service;

import com.paka.medicare.domain.entity.Departement;
import com.paka.medicare.domain.enumeration.SpecialiteMedicale;
import com.paka.medicare.dto.request.DepartementRequest;
import com.paka.medicare.dto.response.DepartementResponse;
import com.paka.medicare.mapper.DepartementMapper;
import com.paka.medicare.repository.DepartementRepository;
import jakarta.persistence.EntityNotFoundException;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DepartementService {

    private final DepartementRepository departementRepository;

    public DepartementResponse createDepartement(DepartementRequest request) {
        Departement departement = DepartementMapper.toEntity(request);
        Departement saved = departementRepository.save(departement);
        return DepartementMapper.toResponse(saved);
    }

    @Transactional(readOnly = true)
    public List<DepartementResponse> getAllDepartements() {
        return DepartementMapper.toResponseList(departementRepository.findAll());
    }

    @Transactional(readOnly = true)
    public DepartementResponse getDepartementById(Long id) {
        Departement departement = departementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Département introuvable avec l'ID : " + id));
        return DepartementMapper.toResponse(departement);
    }

    @Transactional(readOnly = true)
    public List<DepartementResponse> getDepartementsBySpecialite(SpecialiteMedicale specialite) {
        return DepartementMapper.toResponseList(departementRepository.findBySpecialite(specialite));
    }

    public DepartementResponse updateDepartement(Long id, DepartementRequest request) {
        Departement departement = departementRepository.findById(id)
                .orElseThrow(() -> new EntityNotFoundException("Département introuvable avec l'ID : " + id));
        DepartementMapper.updateEntity(departement, request);
        Departement saved = departementRepository.save(departement);
        return DepartementMapper.toResponse(saved);
    }

    public void deleteDepartement(Long id) {
        if (!departementRepository.existsById(id)) {
            throw new EntityNotFoundException("Département introuvable avec l'ID : " + id);
        }
        departementRepository.deleteById(id);
    }
}
