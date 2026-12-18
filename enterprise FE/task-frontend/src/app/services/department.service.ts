
import { Injectable } from '@angular/core';
import { HttpClient, HttpHeaders } from '@angular/common/http';
import { Observable } from 'rxjs';

@Injectable({
  providedIn: 'root'
})
export class DepartmentService {

  private apiUrl = 'http://localhost:8080/api/departments';

  private username = 'manager';
  private password = '123456789';

  private headers = new HttpHeaders({
    'Authorization': 'Basic ' + btoa(this.username + ':' + this.password),
    'Content-Type': 'application/json'
  });

  constructor(private http: HttpClient) { }

  getAllDepartments(): Observable<any> {
    return this.http.get(this.apiUrl, { headers: this.headers });
  }

  getDepartmentById(id: number): Observable<any> {
    return this.http.get(`${this.apiUrl}/${id}`, { headers: this.headers });
  }

  createDepartment(department: any): Observable<any> {
    return this.http.post(this.apiUrl, department, { headers: this.headers });
  }

  updateDepartment(id: number, department: any): Observable<any> {
    return this.http.put(`${this.apiUrl}/${id}`, department, { headers: this.headers });
  }

  deleteDepartment(id: number): Observable<any> {
    return this.http.delete(`${this.apiUrl}/${id}`, { headers: this.headers });
  }

}
