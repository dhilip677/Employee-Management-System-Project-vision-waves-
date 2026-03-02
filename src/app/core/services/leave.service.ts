import { HttpClient } from '@angular/common/http';
import { Injectable } from '@angular/core';
import { Observable } from 'rxjs';
import { Leave } from '../../models/leave.model';

@Injectable({
  providedIn: 'root'
})
export class LeaveService {

  private baseUrl = 'http://localhost:8080/fb/api/leaves';

  constructor(private http: HttpClient) {}

  getAll(): Observable<Leave[]> {
    return this.http.get<Leave[]>(this.baseUrl);
  }

  getById(id: number): Observable<Leave> {
    return this.http.get<Leave>(`${this.baseUrl}/${id}`);
  }

  create(data: Leave): Observable<Leave> {
    return this.http.post<Leave>(this.baseUrl, data);
  }

  update(id: number, data: Leave): Observable<Leave> {
    return this.http.put<Leave>(`${this.baseUrl}/${id}`, data);
  }

  delete(id: number): Observable<void> {
    return this.http.delete<void>(`${this.baseUrl}/${id}`);
  }
}
