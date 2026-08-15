export interface ErrorResponse {
  horodatage: string;
  code: number;
  erreur: string;
  message: string;
  chemin: string;
  erreursValidation?: { [champ: string]: string };
}
