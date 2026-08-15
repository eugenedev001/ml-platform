import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';

import { Table, TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { DialogModule } from 'primeng/dialog';
import { InputTextModule } from 'primeng/inputtext';
import { InputTextareaModule } from 'primeng/inputtextarea';
import { InputNumberModule } from 'primeng/inputnumber';
import { DropdownModule } from 'primeng/dropdown';
import { CalendarModule } from 'primeng/calendar';
import { TagModule } from 'primeng/tag';
import { MessageService, ConfirmationService } from 'primeng/api';

import { DatasetService } from '../../core/services/dataset.service';
import { Dataset, FORMATS_DATASET } from '../../core/models/dataset.model';
import { ErrorResponse } from '../../core/models/error-response.model';

@Component({
  selector: 'app-dataset-list',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    TableModule,
    ButtonModule,
    DialogModule,
    InputTextModule,
    InputTextareaModule,
    InputNumberModule,
    DropdownModule,
    CalendarModule,
    TagModule
  ],
  templateUrl: './dataset-list.component.html',
  styleUrl: './dataset-list.component.scss'
})
export class DatasetListComponent implements OnInit {
  @ViewChild('dt') table!: Table;

  datasets: Dataset[] = [];
  chargement = false;

  dialogVisible = false;
  modeEdition = false;
  soumissionEnCours = false;
  form!: FormGroup;

  formats = FORMATS_DATASET;

  constructor(
    private datasetService: DatasetService,
    private fb: FormBuilder,
    private messageService: MessageService,
    private confirmationService: ConfirmationService
  ) {}

  ngOnInit(): void {
    this.buildForm();
    this.chargerDatasets();
  }

  buildForm(): void {
    this.form = this.fb.group({
      id: [null],
      nom: ['', [Validators.required, Validators.maxLength(150)]],
      description: ['', [Validators.maxLength(2000)]],
      source: ['', [Validators.maxLength(200)]],
      nombreObservations: [null, [Validators.required, Validators.min(0)]],
      format: [null, [Validators.required]],
      dateAjout: [null, [Validators.required]]
    });
  }

  chargerDatasets(): void {
    this.chargement = true;
    this.datasetService.getAll().subscribe({
      next: (data) => {
        this.datasets = data;
        this.chargement = false;
      },
      error: () => {
        this.chargement = false;
        this.messageService.add({
          severity: 'error',
          summary: 'Erreur',
          detail: 'Impossible de charger les datasets.'
        });
      }
    });
  }

  onGlobalFilter(event: Event): void {
    const valeur = (event.target as HTMLInputElement).value;
    this.table.filterGlobal(valeur, 'contains');
  }

  ouvrirCreation(): void {
    this.modeEdition = false;
    this.form.reset();
    this.dialogVisible = true;
  }

  ouvrirEdition(dataset: Dataset): void {
    this.modeEdition = true;
    this.form.reset({
      id: dataset.id,
      nom: dataset.nom,
      description: dataset.description,
      source: dataset.source,
      nombreObservations: dataset.nombreObservations,
      format: dataset.format,
      dateAjout: dataset.dateAjout ? new Date(dataset.dateAjout) : null
    });
    this.dialogVisible = true;
  }

  fermerDialogue(): void {
    this.dialogVisible = false;
  }

  enregistrer(): void {
    if (this.form.invalid) {
      this.form.markAllAsTouched();
      return;
    }

    const valeurs = this.form.value;
    const payload: Dataset = {
      nom: valeurs.nom,
      description: valeurs.description || undefined,
      source: valeurs.source || undefined,
      nombreObservations: valeurs.nombreObservations,
      format: valeurs.format,
      dateAjout: this.versDateIso(valeurs.dateAjout)
    };

    this.soumissionEnCours = true;

    const requete = this.modeEdition && valeurs.id
      ? this.datasetService.update(valeurs.id, payload)
      : this.datasetService.create(payload);

    requete.subscribe({
      next: () => {
        this.soumissionEnCours = false;
        this.dialogVisible = false;
        this.messageService.add({
          severity: 'success',
          summary: 'Succès',
          detail: this.modeEdition ? 'Dataset mis à jour.' : 'Dataset créé.'
        });
        this.chargerDatasets();
      },
      error: (err: HttpErrorResponse) => {
        this.soumissionEnCours = false;
        this.afficherErreurApi(err);
      }
    });
  }

  confirmerSuppression(dataset: Dataset): void {
    this.confirmationService.confirm({
      message: `Voulez-vous vraiment supprimer le dataset « ${dataset.nom} » ?`,
      header: 'Confirmation de suppression',
      icon: 'pi pi-exclamation-triangle',
      acceptLabel: 'Supprimer',
      rejectLabel: 'Annuler',
      acceptButtonStyleClass: 'p-button-danger',
      accept: () => this.supprimer(dataset)
    });
  }

  private supprimer(dataset: Dataset): void {
    if (!dataset.id) {
      return;
    }
    this.datasetService.delete(dataset.id).subscribe({
      next: () => {
        this.messageService.add({ severity: 'success', summary: 'Succès', detail: 'Dataset supprimé.' });
        this.chargerDatasets();
      },
      error: (err: HttpErrorResponse) => this.afficherErreurApi(err)
    });
  }

  private afficherErreurApi(err: HttpErrorResponse): void {
    const erreur = err.error as ErrorResponse | undefined;
    if (erreur?.erreursValidation) {
      Object.entries(erreur.erreursValidation).forEach(([champ, message]) => {
        const control = this.form.get(champ);
        if (control) {
          control.setErrors({ serveur: message });
        }
      });
      this.messageService.add({
        severity: 'error',
        summary: 'Erreur de validation',
        detail: 'Merci de corriger les champs signalés.'
      });
    } else {
      this.messageService.add({
        severity: 'error',
        summary: 'Erreur',
        detail: erreur?.message || 'Une erreur est survenue.'
      });
    }
  }

  private versDateIso(date: Date): string {
    const annee = date.getFullYear();
    const mois = String(date.getMonth() + 1).padStart(2, '0');
    const jour = String(date.getDate()).padStart(2, '0');
    return `${annee}-${mois}-${jour}`;
  }
}
