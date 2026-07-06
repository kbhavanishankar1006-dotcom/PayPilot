import { Component } from '@angular/core';

import { NavbarComponent } from '../navbar/navbar.component';
 
@Component({

  selector: 'app-track-payment',
  templateUrl: './track-payment.component.html',

  styleUrls: ['./track-payment.component.css']

})

export class TrackPaymentComponent {
 
  payments = [
 
    {

      paymentId: 1001,

      billName: 'Electricity Bill',

      amount: 2500,

      paymentDate: '2026-07-10',

      status: 'Completed'

    },
 
    {

      paymentId: 1002,

      billName: 'Water Bill',

      amount: 800,

      paymentDate: '2026-07-12',

      status: 'Scheduled'

    },
 
    {

      paymentId: 1003,

      billName: 'Internet Bill',

      amount: 1200,

      paymentDate: '2026-07-15',

      status: 'Processing'

    },
 
    {

      paymentId: 1004,

      billName: 'Gas Bill',

      amount: 950,

      paymentDate: '2026-07-18',

      status: 'Failed'

    }
 
  ];
 
}
 