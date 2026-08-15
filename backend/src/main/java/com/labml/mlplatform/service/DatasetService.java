package com.labml.mlplatform.service;

import com.labml.mlplatform.dto.DatasetDTO;
import com.labml.mlplatform.entity.Dataset;
import com.labml.mlplatform.exception.ResourceNotFoundException;
import com.labml.mlplatform.repository.DatasetRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class DatasetService {

    private final DatasetRepository datasetRepository;

    public List<DatasetDTO> findAll() {
        return datasetRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public DatasetDTO findById(Long id) {
        return toDTO(getEntityOrThrow(id));
    }

    public DatasetDTO create(DatasetDTO dto) {
        Dataset dataset = toEntity(dto);
        dataset.setId(null);
        return toDTO(datasetRepository.save(dataset));
    }

    public DatasetDTO update(Long id, DatasetDTO dto) {
        Dataset existant = getEntityOrThrow(id);
        existant.setNom(dto.getNom());
        existant.setDescription(dto.getDescription());
        existant.setSource(dto.getSource());
        existant.setNombreObservations(dto.getNombreObservations());
        existant.setFormat(dto.getFormat());
        existant.setDateAjout(dto.getDateAjout());
        return toDTO(datasetRepository.save(existant));
    }

    public void delete(Long id) {
        Dataset existant = getEntityOrThrow(id);
        datasetRepository.delete(existant);
    }

    private Dataset getEntityOrThrow(Long id) {
        return datasetRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Dataset", id));
    }

    private DatasetDTO toDTO(Dataset entity) {
        return DatasetDTO.builder()
                .id(entity.getId())
                .nom(entity.getNom())
                .description(entity.getDescription())
                .source(entity.getSource())
                .nombreObservations(entity.getNombreObservations())
                .format(entity.getFormat())
                .dateAjout(entity.getDateAjout())
                .nombreExperimentations(entity.getExperimentations() != null ? entity.getExperimentations().size() : 0)
                .build();
    }

    private Dataset toEntity(DatasetDTO dto) {
        return Dataset.builder()
                .id(dto.getId())
                .nom(dto.getNom())
                .description(dto.getDescription())
                .source(dto.getSource())
                .nombreObservations(dto.getNombreObservations())
                .format(dto.getFormat())
                .dateAjout(dto.getDateAjout())
                .build();
    }
}
