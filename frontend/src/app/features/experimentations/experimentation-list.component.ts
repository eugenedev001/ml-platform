import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';
import { forkJoin } from 'rxjs';

import { Table, TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { DialogModule } from 'primeng/dialog';
import { InputNumberModule } from 'primeng/inputnumber';
import { DropdownModule } from 'primeng/dropdown';
import { CalendarModule } from 'primeng/calendar';
import { InputTextModule } from 'primeng/inputtext';
import { MessageService, ConfirmationService } from 'primeng/api';

import { ExperimentationService } from '../../core/services/experimentation.service';
import { DatasetService } from '../../core/services/dataset.service';
import { ModeleMLService } from '../../core/services/modele-ml.service';
import { Experimentation } from '../../core/models/experimentation.model';
import { Dataset } from '../../core/models/dataset.model';
import { ModeleML } from '../../core/models/modele-ml.model';
import { ErrorResponse } from '../../core/models/error-response.model';

interface OptionListe {
  label: string;
  value: number;
}

@Component({
  selector: 'app-experimentation-list',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    TableModule,
    ButtonModule,
    DialogModule,
    InputNumberModule,
    DropdownModule,
    CalendarModule,
    InputTextModule
  ],
  templateUrl: './experimentation-list.component.html',
  styleUrl: './experimentation-list.component.scss'
})
export class ExperimentationListComponent implements OnInit {
  @ViewChild('dt') table!: Table;

  experimentations: Experimentation[] = [];
  chargement = false;

  optionsDatasets: OptionListe[] = [];
  optionsModeles: OptionListe[] = [];

  dialogVisible = false;
  modeEdition = false;
  soumissionEnCours = false;
  form!: FormGroup;

  constructor(
    private experimentationService: ExperimentationService,
    private datasetService: DatasetService,
    private modeleService: ModeleMLService,
    private fb: FormBuilder,
    private messageService: MessageService,
    private confirmationService: ConfirmationService
  ) {}

  ngOnInit(): void {
    this.buildForm();
    this.chargerDonnees();
  }

  buildForm(): void {
    this.form = this.fb.group({
      id: [null],
      datasetId: [null, [Validators.required]],
      modeleId: [null, [Validators.required]],
      accuracy: [null, [Validators.required, Validators.min(0), Validators.max(1)]],
      f1Score: [null, [Validators.required, Validators.min(0), Validators.max(1)]],
      dureeEntrainement: [null, [Validators.required, Validators.min(0)]],
      dateExecution: [null, [Validators.required]]
    });
  }

  chargerDonnees(): void {
    this.chargement = true;
    forkJoin({
      experimentations: this.experimentationService.getAll(),
      datasets: this.datasetService.getAll(),
      modeles: this.modeleService.getAll()
    }).subscribe({
      next: ({ experimentations, datasets, modeles }) => {
        this.experimentations = experimentations;
        this.optionsDatasets = datasets.map((d: Dataset) => ({ label: d.nom, value: d.id as number }));
        this.optionsModeles = modeles.map((m: ModeleML) => ({ label: m.nom, value: m.id as number }));
        this.chargement = false;
      },
      error: () => {
        this.chargement = false;
        this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Impossible de charger les expérimentations.' });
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

  ouvrirEdition(experimentation: Experimentation): void {
    this.modeEdition = true;
    this.form.reset({
      id: experimentation.id,
      datasetId: experimentation.datasetId,
      modeleId: experimentation.modeleId,
      accuracy: experimentation.accuracy,
      f1Score: experimentation.f1Score,
      dureeEntrainement: experimentation.dureeEntrainement,
      dateExecution: experimentation.dateExecution ? new Date(experimentation.dateExecution) : null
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
    const payload: Experimentation = {
      datasetId: valeurs.datasetId,
      modeleId: valeurs.modeleId,
      accuracy: valeurs.accuracy,
      f1Score: valeurs.f1Score,
      dureeEntrainement: valeurs.dureeEntrainement,
      dateExecution: this.versDateIso(valeurs.dateExecution)
    };

    this.soumissionEnCours = true;

    const requete = this.modeEdition && valeurs.id
      ? this.experimentationService.update(valeurs.id, payload)
      : this.experimentationService.create(payload);

    requete.subscribe({
      next: () => {
        this.soumissionEnCours = false;
        this.dialogVisible = false;
        this.messageService.add({
          severity: 'success',
          summary: 'Succès',
          detail: this.modeEdition ? 'Expérimentation mise à jour.' : 'Expérimentation créée.'
        });
        this.chargerDonnees();
      },
      error: (err: HttpErrorResponse) => {
        this.soumissionEnCours = false;
        this.afficherErreurApi(err);
      }
    });
  }

  confirmerSuppression(experimentation: Experimentation): void {
    this.confirmationService.confirm({
      message: `Voulez-vous vraiment supprimer cette expérimentation (${experimentation.datasetNom} / ${experimentation.modeleNom}) ?`,
      header: 'Confirmation de suppression',
      icon: 'pi pi-exclamation-triangle',
      acceptLabel: 'Supprimer',
      rejectLabel: 'Annuler',
      acceptButtonStyleClass: 'p-button-danger',
      accept: () => this.supprimer(experimentation)
    });
  }

  private supprimer(experimentation: Experimentation): void {
    if (!experimentation.id) {
      return;
    }
    this.experimentationService.delete(experimentation.id).subscribe({
      next: () => {
        this.messageService.add({ severity: 'success', summary: 'Succès', detail: 'Expérimentation supprimée.' });
        this.chargerDonnees();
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
