import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';

import { Bill } from '../../models/bill';
 
@Injectable({

  providedIn: 'root'

})

export class BillService {
 
  private apiUrl = 'http://localhost:9090/api/bills';
 
  constructor(private http: HttpClient) { }
 
  getAllBills(): Observable<Bill[]> {

    return this.http.get<Bill[]>(this.apiUrl);

  }
 
  getBillById(id: number): Observable<Bill> {

    return this.http.get<Bill>(`${this.apiUrl}/${id}`);

  }
 
  addBill(bill: Bill): Observable<Bill> {

    return this.http.post<Bill>(this.apiUrl, bill);

  }
 
  updateBill(id: number, bill: Bill): Observable<Bill> {

    return this.http.put<Bill>(`${this.apiUrl}/${id}`, bill);

  }
 
  deleteBill(id: number): Observable<any> {

    return this.http.delete(`${this.apiUrl}/${id}`);

  }
 
}
 