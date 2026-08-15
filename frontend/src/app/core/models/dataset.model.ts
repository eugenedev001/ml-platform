export type FormatDataset = 'CSV' | 'JSON' | 'IMAGES' | 'TEXTE' | 'PARQUET' | 'AUTRE';

export const FORMATS_DATASET: FormatDataset[] = ['CSV', 'JSON', 'IMAGES', 'TEXTE', 'PARQUET', 'AUTRE'];

export interface Dataset {
  id?: number;
  nom: string;
  description?: string;
  source?: string;
  nombreObservations: number;
  format: FormatDataset;
  dateAjout: string; // format ISO (yyyy-MM-dd)
  nombreExperimentations?: number;
}
