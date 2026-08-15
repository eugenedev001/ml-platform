import { Component, OnInit, ViewChild } from '@angular/core';
import { CommonModule } from '@angular/common';
import { FormBuilder, FormGroup, ReactiveFormsModule, Validators } from '@angular/forms';
import { HttpErrorResponse } from '@angular/common/http';

import { Table, TableModule } from 'primeng/table';
import { ButtonModule } from 'primeng/button';
import { DialogModule } from 'primeng/dialog';
import { InputTextModule } from 'primeng/inputtext';
import { DropdownModule } from 'primeng/dropdown';
import { CalendarModule } from 'primeng/calendar';
import { TagModule } from 'primeng/tag';
import { MessageService, ConfirmationService } from 'primeng/api';

import { ModeleMLService } from '../../core/services/modele-ml.service';
import { ModeleML, TYPES_MODELE } from '../../core/models/modele-ml.model';
import { ErrorResponse } from '../../core/models/error-response.model';

@Component({
  selector: 'app-modele-list',
  standalone: true,
  imports: [
    CommonModule,
    ReactiveFormsModule,
    TableModule,
    ButtonModule,
    DialogModule,
    InputTextModule,
    DropdownModule,
    CalendarModule,
    TagModule
  ],
  templateUrl: './modele-list.component.html',
  styleUrl: './modele-list.component.scss'
})
export class ModeleListComponent implements OnInit {
  @ViewChild('dt') table!: Table;

  modeles: ModeleML[] = [];
  chargement = false;

  dialogVisible = false;
  modeEdition = false;
  soumissionEnCours = false;
  form!: FormGroup;

  types = TYPES_MODELE;

  constructor(
    private modeleService: ModeleMLService,
    private fb: FormBuilder,
    private messageService: MessageService,
    private confirmationService: ConfirmationService
  ) {}

  ngOnInit(): void {
    this.buildForm();
    this.chargerModeles();
  }

  buildForm(): void {
    this.form = this.fb.group({
      id: [null],
      nom: ['', [Validators.required, Validators.maxLength(150)]],
      type: [null, [Validators.required]],
      algorithme: ['', [Validators.required, Validators.maxLength(150)]],
      version: ['', [Validators.required, Validators.maxLength(30)]],
      dateCreation: [null, [Validators.required]]
    });
  }

  chargerModeles(): void {
    this.chargement = true;
    this.modeleService.getAll().subscribe({
      next: (data) => {
        this.modeles = data;
        this.chargement = false;
      },
      error: () => {
        this.chargement = false;
        this.messageService.add({ severity: 'error', summary: 'Erreur', detail: 'Impossible de charger les modèles.' });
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

  ouvrirEdition(modele: ModeleML): void {
    this.modeEdition = true;
    this.form.reset({
      id: modele.id,
      nom: modele.nom,
      type: modele.type,
      algorithme: modele.algorithme,
      version: modele.version,
      dateCreation: modele.dateCreation ? new Date(modele.dateCreation) : null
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
    const payload: ModeleML = {
      nom: valeurs.nom,
      type: valeurs.type,
      algorithme: valeurs.algorithme,
      version: valeurs.version,
      dateCreation: this.versDateIso(valeurs.dateCreation)
    };

    this.soumissionEnCours = true;

    const requete = this.modeEdition && valeurs.id
      ? this.modeleService.update(valeurs.id, payload)
      : this.modeleService.create(payload);

    requete.subscribe({
      next: () => {
        this.soumissionEnCours = false;
        this.dialogVisible = false;
        this.messageService.add({
          severity: 'success',
          summary: 'Succès',
          detail: this.modeEdition ? 'Modèle mis à jour.' : 'Modèle créé.'
        });
        this.chargerModeles();
      },
      error: (err: HttpErrorResponse) => {
        this.soumissionEnCours = false;
        this.afficherErreurApi(err);
      }
    });
  }

  confirmerSuppression(modele: ModeleML): void {
    this.confirmationService.confirm({
      message: `Voulez-vous vraiment supprimer le modèle « ${modele.nom} » ?`,
      header: 'Confirmation de suppression',
      icon: 'pi pi-exclamation-triangle',
      acceptLabel: 'Supprimer',
      rejectLabel: 'Annuler',
      acceptButtonStyleClass: 'p-button-danger',
      accept: () => this.supprimer(modele)
    });
  }

  private supprimer(modele: ModeleML): void {
    if (!modele.id) {
      return;
    }
    this.modeleService.delete(modele.id).subscribe({
      next: () => {
        this.messageService.add({ severity: 'success', summary: 'Succès', detail: 'Modèle supprimé.' });
        this.chargerModeles();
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
