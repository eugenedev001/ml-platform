export type TypeModele = 'CLASSIFICATION' | 'REGRESSION' | 'CLUSTERING' | 'AUTRE';

export const TYPES_MODELE: TypeModele[] = ['CLASSIFICATION', 'REGRESSION', 'CLUSTERING', 'AUTRE'];

export interface ModeleML {
  id?: number;
  nom: string;
  type: TypeModele;
  algorithme: string;
  version: string;
  dateCreation: string; // format ISO (yyyy-MM-dd)
  nombreExperimentations?: number;
}
