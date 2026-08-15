package com.labml.mlplatform.service;

import com.labml.mlplatform.dto.ModeleMLDTO;
import com.labml.mlplatform.entity.ModeleML;
import com.labml.mlplatform.exception.ResourceNotFoundException;
import com.labml.mlplatform.repository.ModeleMLRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ModeleMLService {

    private final ModeleMLRepository modeleMLRepository;

    public List<ModeleMLDTO> findAll() {
        return modeleMLRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public ModeleMLDTO findById(Long id) {
        return toDTO(getEntityOrThrow(id));
    }

    public ModeleMLDTO create(ModeleMLDTO dto) {
        ModeleML modele = toEntity(dto);
        modele.setId(null);
        return toDTO(modeleMLRepository.save(modele));
    }

    public ModeleMLDTO update(Long id, ModeleMLDTO dto) {
        ModeleML existant = getEntityOrThrow(id);
        existant.setNom(dto.getNom());
        existant.setType(dto.getType());
        existant.setAlgorithme(dto.getAlgorithme());
        existant.setVersion(dto.getVersion());
        existant.setDateCreation(dto.getDateCreation());
        return toDTO(modeleMLRepository.save(existant));
    }

    public void delete(Long id) {
        ModeleML existant = getEntityOrThrow(id);
        modeleMLRepository.delete(existant);
    }

    private ModeleML getEntityOrThrow(Long id) {
        return modeleMLRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("ModeleML", id));
    }

    private ModeleMLDTO toDTO(ModeleML entity) {
        return ModeleMLDTO.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .type(entity.getType())
                .algorithme(entity.getAlgorithme())
                .version(entity.getVersion())
                .dateCreation(entity.getDateCreation())
                .nombreExperimentations(entity.getExperimentations() != null ? entity.getExperimentations().size() : 0)
                .build();
    }

    private ModeleML toEntity(ModeleMLDTO dto) {
        return ModeleML.builder()
                .id(dto.getId())
                .nom(dto.getNom())
                .type(dto.getType())
                .algorithme(dto.getAlgorithme())
                .version(dto.getVersion())
                .dateCreation(dto.getDateCreation())
                .build();
    }
}
