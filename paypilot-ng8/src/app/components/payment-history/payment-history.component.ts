import { Component } from '@angular/core';

import { NavbarComponent } from '../navbar/navbar.component';
 
@Component({

  selector: 'app-payment-history',
  templateUrl: './payment-history.component.html',

  styleUrls: ['./payment-history.component.css']

})

export class PaymentHistoryComponent {
 
  paymentHistory = [
 
    {

      transactionId: 'TXN1001',

      billName: 'Electricity Bill',

      amount: 2500,

      paymentMethod: 'UPI',

      paymentDate: '2026-07-10',

      status: 'Success'

    },
 
    {

      transactionId: 'TXN1002',

      billName: 'Water Bill',

      amount: 800,

      paymentMethod: 'Credit Card',

      paymentDate: '2026-07-12',

      status: 'Success'

    },
 
    {

      transactionId: 'TXN1003',

      billName: 'Internet Bill',

      amount: 1200,

      paymentMethod: 'Net Banking',

      paymentDate: '2026-07-15',

      status: 'Success'

    }
 
  ];
 
}
 