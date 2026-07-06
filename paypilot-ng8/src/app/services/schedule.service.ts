import { Injectable } from '@angular/core';

import { HttpClient } from '@angular/common/http';

import { Observable } from 'rxjs';

import { Schedule } from '../../models/schedule';
 
@Injectable({

  providedIn: 'root'

})

export class ScheduleService {
 
  private apiUrl = 'http://localhost:9090/api/schedules';
 
  constructor(private http: HttpClient) { }
 
  getAllSchedules(): Observable<Schedule[]> {

    return this.http.get<Schedule[]>(this.apiUrl);

  }
 
  schedulePayment(schedule: Schedule): Observable<Schedule> {

    return this.http.post<Schedule>(this.apiUrl, schedule);

  }
 
  updateSchedule(id: number, schedule: Schedule): Observable<Schedule> {

    return this.http.put<Schedule>(`${this.apiUrl}/${id}`, schedule);

  }
 
  deleteSchedule(id: number): Observable<any> {

    return this.http.delete(`${this.apiUrl}/${id}`);

  }
 
}
 