import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';
 
@Injectable({

  providedIn: 'root'

})

export class AuthService {
 
  // Change this URL to your Spring Boot backend URL

  private apiUrl = 'http://localhost:9090/api/auth';
 
  constructor(private http: HttpClient) {}
 
  login(loginData: any): Observable<any> {

    return this.http.post(`${this.apiUrl}/login`, loginData);

  }
 
  register(userData: any): Observable<any> {

    return this.http.post(`${this.apiUrl}/register`, userData);

  }
 
  logout(): void {

    localStorage.removeItem('token');

    localStorage.removeItem('user');

  }
 
  saveToken(token: string): void {

    localStorage.setItem('token', token);

  }
 
  getToken(): string | null {

    return localStorage.getItem('token');

  }
 
  isLoggedIn(): boolean {

    return this.getToken() !== null;

  }
 
}
 