import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Performance } from '../../models/performance.model';

@Injectable({
  providedIn: 'root'
})
export class PerformanceService {

  private baseUrl = 'http://localhost:8080/fb/api/performance';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Performance[]> {
    return this.http.get<Performance[]>(this.baseUrl);
  }

  getById(id: number): Observable<Performance> {
    return this.http.get<Performance>(`${this.baseUrl}/${id}`);
  }

  create(data: Performance): Observable<Performance> {
    return this.http.post<Performance>(this.baseUrl, data);
  }

  update(id: number, data: Performance): Observable<Performance> {
    return this.http.put<Performance>(`${this.baseUrl}/${id}`, data);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
