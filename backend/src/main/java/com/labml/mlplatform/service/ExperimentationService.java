package com.labml.mlplatform.service;

import com.labml.mlplatform.dto.ExperimentationDTO;
import com.labml.mlplatform.entity.Dataset;
import com.labml.mlplatform.entity.Experimentation;
import com.labml.mlplatform.entity.ModeleML;
import com.labml.mlplatform.exception.ResourceNotFoundException;
import com.labml.mlplatform.repository.DatasetRepository;
import com.labml.mlplatform.repository.ExperimentationRepository;
import com.labml.mlplatform.repository.ModeleMLRepository;
import lombok.RequiredArgsConstructor;
import org.springframework.stereotype.Service;
import org.springframework.transaction.annotation.Transactional;

import java.util.List;

@Service
@RequiredArgsConstructor
@Transactional
public class ExperimentationService {

    private final ExperimentationRepository experimentationRepository;
    private final DatasetRepository datasetRepository;
    private final ModeleMLRepository modeleMLRepository;

    public List<ExperimentationDTO> findAll() {
        return experimentationRepository.findAll().stream()
                .map(this::toDTO)
                .toList();
    }

    public ExperimentationDTO findById(Long id) {
        return toDTO(getEntityOrThrow(id));
    }

    public ExperimentationDTO create(ExperimentationDTO dto) {
        Experimentation experimentation = new Experimentation();
        applyDtoToEntity(dto, experimentation);
        return toDTO(experimentationRepository.save(experimentation));
    }

    public ExperimentationDTO update(Long id, ExperimentationDTO dto) {
        Experimentation existant = getEntityOrThrow(id);
        applyDtoToEntity(dto, existant);
        return toDTO(experimentationRepository.save(existant));
    }

    public void delete(Long id) {
        Experimentation existant = getEntityOrThrow(id);
        experimentationRepository.delete(existant);
    }

    private void applyDtoToEntity(ExperimentationDTO dto, Experimentation entity) {
        Dataset dataset = datasetRepository.findById(dto.getDatasetId())
                .orElseThrow(() -> ResourceNotFoundException.of("Dataset", dto.getDatasetId()));
        ModeleML modele = modeleMLRepository.findById(dto.getModeleId())
                .orElseThrow(() -> ResourceNotFoundException.of("ModeleML", dto.getModeleId()));

        entity.setDataset(dataset);
        entity.setModele(modele);
        entity.setAccuracy(dto.getAccuracy());
        entity.setF1Score(dto.getF1Score());
        entity.setDureeEntrainement(dto.getDureeEntrainement());
        entity.setDateExecution(dto.getDateExecution());
    }

    private Experimentation getEntityOrThrow(Long id) {
        return experimentationRepository.findById(id)
                .orElseThrow(() -> ResourceNotFoundException.of("Experimentation", id));
    }

    private ExperimentationDTO toDTO(Experimentation entity) {
        return ExperimentationDTO.builder()
                .id(entity.getId())
                .datasetId(entity.getDataset().getId())
                .datasetNom(entity.getDataset().getNom())
                .modeleId(entity.getModele().getId())
                .modeleNom(entity.getModele().getNom())
                .accuracy(entity.getAccuracy())
                .f1Score(entity.getF1Score())
                .dureeEntrainement(entity.getDureeEntrainement())
                .dateExecution(entity.getDateExecution())
                .build();
    }
}
