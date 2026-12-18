import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class JobPositionService {

  private apiUrl = 'http://localhost:8080/api/job-positions';

  private username = 'manager';
  private password = '123456789';

  private headers = new HttpHeaders({
    'Authorization': 'Basic ' + btoa(this.username + ':' + this.password),
    'Content-Type': 'application/json'
  });

  constructor(private http: HttpClient) { }

  getAllJobPositions(): Observable<any> {
    return this.http.get(this.apiUrl, { headers: this.headers });
  }

  createJobPosition(jobPosition: any): Observable<any> {
    return this.http.post(this.apiUrl, jobPosition, { headers: this.headers });
  }

  updateJobPosition(id: number, jobPosition: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}`, jobPosition, { headers: this.headers });
  }

  deleteJobPosition(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${id}`, { headers: this.headers });
  }
}