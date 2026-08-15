import { Injectable } from '@angular/core';
import { HttpClient } from '@angular/common/http';
import { Observable } from 'rxjs';
import { environment } from '../../../environments/environment';
import { Experimentation } from '../models/experimentation.model';

@Injectable({ providedIn: 'root' })
export class ExperimentationService {
  private readonly baseUrl = `${environment.apiUrl}/experimentations`;

  constructor(private http: HttpClient) {}

  getAll(): Observable<Experimentation[]> {
    return this.http.get<Experimentation[]>(this.baseUrl);
  }

  getById(id: number): Observable<Experimentation> {
    return this.http.get<Experimentation>(`${this.baseUrl}/${id}`);
  }

  create(experimentation: Experimentation): Observable<Experimentation> {
    return this.http.post<Experimentation>(this.baseUrl, experimentation);
  }

  update(id: number, experimentation: Experimentation): Observable<Experimentation> {
    return this.http.put<Experimentation>(`${this.baseUrl}/${id}`, experimentation);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
