
import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class InternalRequestService {

  private apiUrl = 'http://localhost:8080/api/requests';

  private username = 'manager';
  private password = '123456789';

  private headers = new HttpHeaders({
    'Authorization': 'Basic ' + btoa(this.username + ':' + this.password),
    'Content-Type': 'application/json'
  });

  constructor(private http: HttpClient) {}

  getAllRequests(): Observable<any> {
    return this.http.get(this.apiUrl, { headers: this.headers });
  }

  createRequest(request: any): Observable<any> {
    return this.http.post(this.apiUrl, request, { headers: this.headers });
  }

  updateRequest(id: number, request: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}`, request, {
      headers: this.headers
    });
  }

  deleteRequest(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${id}`, {
      headers: this.headers
    });
  }

  approveRequest(id: number, decisionData: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}/approve`, decisionData, {
      headers: this.headers
    });
  }

  rejectRequest(id: number, decisionData: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}/reject`, decisionData, {
      headers: this.headers
    });
  }
}
