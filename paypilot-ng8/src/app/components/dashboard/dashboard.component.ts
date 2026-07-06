import { Component } from '@angular/core';

import { NavbarComponent } from '../navbar/navbar.component';
 
@Component({

  selector: 'app-dashboard',
  templateUrl: './dashboard.component.html',

  styleUrls: ['./dashboard.component.css']

})

export class DashboardComponent {
 
  totalBills = 12;

  pendingBills = 5;

  paidBills = 7;

  upcomingPayments = 3;
 
}
 